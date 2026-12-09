package questions_manager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuestionManager {

    private String nombreFichero;
    private List<String> preguntas;
    private Random random;

    public QuestionManager() {
        this.preguntas = new ArrayList<>();
        this.random = new Random();
    }

    public String getNombreFichero() {
        return nombreFichero;
    }

    public void setNombreFichero(String nombreFichero) {
        this.nombreFichero = nombreFichero;
    }

    public List<String> getPreguntas() {
        return preguntas;
    }

    public void cargarPreguntas() throws IOException {
        preguntas.clear();

        if (nombreFichero == null || nombreFichero.isBlank()) {
            throw new IllegalStateException("No se ha indicado ningún fichero.");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                linea = linea.trim();

                if (!linea.isEmpty()) {
                    preguntas.add(linea);
                }
            }
        }
    }

    public String dameUnaPregunta() {
        if (preguntas.isEmpty()) {
            System.out.println("No quedan preguntas disponibles.");
            return null;
        }

        int indiceAleatorio = random.nextInt(preguntas.size());
        String pregunta = preguntas.remove(indiceAleatorio);

        System.out.println("Pregunta seleccionada: " + pregunta);
        return pregunta;
    }

    public String dameUltimaPregunta() {
        if (preguntas.isEmpty()) {
            System.out.println("No hay preguntas cargadas.");
            return null;
        }

        String ultimaPregunta = preguntas.get(preguntas.size() - 1);
        System.out.println("Última pregunta: " + ultimaPregunta);
        return ultimaPregunta;
    }

}
