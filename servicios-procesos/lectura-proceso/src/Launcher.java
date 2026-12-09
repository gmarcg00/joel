import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Launcher {
    public static void main(String[] args) throws IOException {
        ProcessBuilder pb = new ProcessBuilder("java", "MainEscribirFichero");
        Process process = pb.start();

        Map<String,String> map = pb.environment();
        List<String> commands =  pb.command();

        ProcessBuilder pbCommand = pb.command("","","");
    }
}
