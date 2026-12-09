import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class EjecutaCapicua {
    public static void main(String[] args) {
        try {
            System.out.print("Introduce un numero: ");
            BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
            String entrada = teclado.readLine();

            Process proceso = crearProcesoCapicua();

            try (BufferedWriter entradaProceso = new BufferedWriter(
                    new OutputStreamWriter(proceso.getOutputStream()))) {
                if (entrada != null) {
                    entradaProceso.write(entrada);
                }
                entradaProceso.newLine();
            }

            mostrarSalida(proceso);
            int codigoSalida = proceso.waitFor();

            if (codigoSalida != 0) {
                System.err.println("Capicua ha finalizado con codigo " + codigoSalida + ".");
            }
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("La ejecucion se ha interrumpido.");
        }
    }

    private static Process crearProcesoCapicua() throws IOException {
        return new ProcessBuilder(
                obtenerComandoJava(),
                "-cp",
                System.getProperty("java.class.path"),
                "Capicua"
        ).start();
    }

    private static void mostrarSalida(Process proceso) throws IOException {
        try (BufferedReader salida = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
             BufferedReader errores = new BufferedReader(new InputStreamReader(proceso.getErrorStream()))) {
            String linea;

            while ((linea = salida.readLine()) != null) {
                System.out.println(linea);
            }

            while ((linea = errores.readLine()) != null) {
                System.err.println(linea);
            }
        }
    }

    private static String obtenerComandoJava() {
        return System.getProperty("java.home") + "\\bin\\java";
    }
}
