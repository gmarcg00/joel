import java.io.File;
import java.io.IOException;

public class EjecutaCapicuaFichero {
    public static void main(String[] args) {
        String ficheroEntrada = args.length > 0 ? args[0] : "entrada.txt";
        String ficheroErrores = args.length > 1 ? args[1] : "errores.txt";

        File entrada = new File(ficheroEntrada);
        File errores = new File(ficheroErrores);

        if (!entrada.exists() || !entrada.isFile()) {
            System.err.println("No existe el fichero de entrada: " + entrada.getAbsolutePath());
            return;
        }

        try {
            ProcessBuilder constructor = new ProcessBuilder(
                    obtenerComandoJava(),
                    "-cp",
                    System.getProperty("java.class.path"),
                    "Capicua"
            );
            constructor.redirectInput(entrada);
            constructor.redirectOutput(ProcessBuilder.Redirect.INHERIT);
            constructor.redirectError(errores);

            Process proceso = constructor.start();
            int codigoSalida = proceso.waitFor();

            if (codigoSalida != 0) {
                System.err.println("Capicua ha finalizado con codigo " + codigoSalida + ".");
            }

            System.out.println("Errores redirigidos a: " + errores.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("La ejecucion se ha interrumpido.");
        }
    }

    private static String obtenerComandoJava() {
        return System.getProperty("java.home") + "\\bin\\java";
    }
}
