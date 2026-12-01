package quizportugues;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception erro) {
                // Se não for possível usar o visual do sistema, o Java usará o padrão.
            }
            new TelaQuiz().setVisible(true);
        });
    }
}