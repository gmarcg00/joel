import java.io.File;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            ProcessBuilder pb = new ProcessBuilder();
            pb.command("cmd.exe", "/C");

            // 2. Definimos el directorio de trabajo donde está tu código/script
            pb.directory(new File("/repos/otros/joel/Servicios y Procesos/Process Redirect/src"));

            File ficheroSalida = new File("salida.txt");
            File ficheroError = new File("error.txt");
            File fichero = new File("fichero.bat");

            pb.redirectOutput(ficheroSalida);
            pb.redirectError(ficheroError);
            pb.redirectInput(fichero);

            pb.start();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}