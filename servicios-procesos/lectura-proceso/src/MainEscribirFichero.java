import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainEscribirFichero {
    public static void main(String[] args) {
        File fichero = new File("SVCHOST.txt");
        String comando = "tasklist /svc /fi \"imagename eq svchost.exe\"";
        Runtime runtime = Runtime.getRuntime();
        try {
            String linea = "";
            Process proceso = runtime.exec(comando);
            InputStream salida = proceso.getInputStream();

            BufferedReader lector = new BufferedReader(new InputStreamReader(salida));
            PrintWriter escritor = new PrintWriter(new FileOutputStream(fichero));
            while((linea = lector.readLine()) != null) {
                escritor.print(linea);
            }
            escritor.close();
            lector.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}