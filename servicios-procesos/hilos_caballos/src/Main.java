import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final int SALIDA_FICHERO = 1;
    private static final int SALIDA_PANTALLA = 2;
    private static final Path FICHERO_RESULTADO = Path.of("resultado_carrera.txt");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        mostrarMenu();
        int opcion = leerEntero(scanner, "Seleccione una opcion: ");

        if (opcion != SALIDA_FICHERO && opcion != SALIDA_PANTALLA) {
            System.out.println("Error: la opcion seleccionada no es valida. Fin del programa.");
            return;
        }

        int numeroCaballos = leerEntero(scanner, "Introduzca el numero de caballos: ");
        int distancia = leerEntero(scanner, "Introduzca el numero de metros a recorrer: ");

        if (numeroCaballos <= 0 || distancia <= 0) {
            System.out.println("Error: el numero de caballos y la distancia deben ser mayores que cero.");
            return;
        }

        try {
            List<String> salidaCarrera = ejecutarCarrera(numeroCaballos, distancia);

            if (opcion == SALIDA_PANTALLA) {
                salidaCarrera.forEach(System.out::println);
            } else {
                escribirResultado(salidaCarrera);
                System.out.println("Resultado guardado en el fichero: " + FICHERO_RESULTADO.toAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("Error de comunicacion con el proceso de la carrera: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("La ejecucion de la carrera ha sido interrumpida.");
        }
    }

    private static void mostrarMenu() {
        System.out.println("=== Carrera de caballos ===");
        System.out.println("1. Salida a fichero");
        System.out.println("2. Salida por pantalla");
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);

        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Debe introducir un numero entero. " + mensaje);
        }

        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static List<String> ejecutarCarrera(int numeroCaballos, int distancia)
            throws IOException, InterruptedException {
        String javaBinario = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        String classpath = System.getProperty("java.class.path");

        ProcessBuilder processBuilder = new ProcessBuilder(
                javaBinario,
                "-cp",
                classpath,
                "CarreraCaballos",
                String.valueOf(numeroCaballos),
                String.valueOf(distancia)
        );
        processBuilder.redirectErrorStream(true);

        Process procesoCarrera = processBuilder.start();
        List<String> lineas = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(procesoCarrera.getInputStream(), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                lineas.add(linea);
            }
        }

        int codigoSalida = procesoCarrera.waitFor();
        if (codigoSalida != 0) {
            lineas.add("El proceso CarreraCaballos finalizo con codigo de error: " + codigoSalida);
        }

        return lineas;
    }

    private static void escribirResultado(List<String> lineas) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(FICHERO_RESULTADO, StandardCharsets.UTF_8)) {
            for (String linea : lineas) {
                writer.write(linea);
                writer.newLine();
            }
        }
    }
}
