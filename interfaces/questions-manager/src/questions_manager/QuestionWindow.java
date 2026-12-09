package questions_manager;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.IOException;


public class QuestionWindow extends JFrame {

    private JLabel lblArchivo;
    private JTextField txtArchivo;
    private JButton btnBuscar;

    private QuestionManager questionManager;

    public QuestionWindow(){
        questionManager = new QuestionManager();
        inicializarComponentes();
        configurarVentana();
    }

    private void inicializarComponentes() {
        lblArchivo = new JLabel("Archivo");
        txtArchivo = new JTextField(25);
        txtArchivo.setEditable(false);

        btnBuscar = new JButton("Buscar");

        btnBuscar.addActionListener(e -> seleccionarFichero());
    }

    private void configurarVentana() {
        setTitle("Selector de preguntas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 120);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 20));

        panel.add(lblArchivo);
        panel.add(txtArchivo);
        panel.add(btnBuscar);

        setContentPane(panel);
    }

    private void seleccionarFichero() {
        JFileChooser fileChooser = new JFileChooser();

        FileNameExtensionFilter filtro = new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt");
        fileChooser.setFileFilter(filtro);
        fileChooser.setAcceptAllFileFilterUsed(false);

        int resultado = fileChooser.showOpenDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            String rutaCompleta = fileChooser.getSelectedFile().getAbsolutePath();
            txtArchivo.setText(rutaCompleta);

            questionManager.setNombreFichero(rutaCompleta);

            try {
                questionManager.cargarPreguntas();
                JOptionPane.showMessageDialog(this,
                        "Preguntas cargadas correctamente.\nTotal: " + questionManager.getPreguntas().size(),
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);

                // Ejemplos de uso:
                // gestorPreguntas.dameUnaPregunta();
                // gestorPreguntas.dameUltimaPregunta();

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error al leer el fichero: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
