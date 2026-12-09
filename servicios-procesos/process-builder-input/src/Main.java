import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder();
        File file = new File("fichero.txt");
        String comando = args[0];
        List<String> comandos = List.of("CMD", "/C", comando);
        String linea = "";
        pb.command(comandos);
        try {
            //pb.redirectOutput(file);
            Process process = pb.start();
            InputStream input = process.getInputStream();

            BufferedReader lector = new BufferedReader(new InputStreamReader(input));
            BufferedWriter escritor = new BufferedWriter(new FileWriter(file));

            while((linea = lector.readLine()) != null) {
                System.out.println(linea);
                escritor.write(linea);
                escritor.newLine();
            }
            lector.close();
            escritor.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}