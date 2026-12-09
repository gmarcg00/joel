package questions_manager;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            QuestionWindow questionWindow = new QuestionWindow();
            questionWindow.setVisible(true);
        });
    }
}