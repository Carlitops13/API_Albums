import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Practica2 extends JFrame {
    private JRadioButton rb1Yes, rb1Sometimes, rb1No;
    private JRadioButton rb2Yes, rb2Sometimes, rb2No;
    private JRadioButton rb3Yes, rb3Sometimes, rb3No;

    public Practica2() {
        super("Formulario 2 — Encuesta de Tres Preguntas");
        initComponents();
    }

    private void initComponents() {
        // Intento aplicar L&F del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        Font labelFont = new Font("Segoe UI", Font.BOLD, 12);
        Font questionFont = new Font("Segoe UI", Font.BOLD, 14);
        Font buttonFont = new Font("Segoe UI", Font.PLAIN, 14);


        JPanel main = new JPanel();
        main.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));


        JLabel titleLabel = new JLabel("Encuesta Rápida");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        main.add(titleLabel);
        main.add(Box.createVerticalStrut(16));


        main.add(createQuestionPanel(
            "¿Deseas seguir una maestría?",
            new JRadioButton[]{rb1Yes = new JRadioButton("Sí"),
                             rb1Sometimes = new JRadioButton("A veces"),
                             rb1No = new JRadioButton("No")},
            questionFont, labelFont
        ));
        main.add(Box.createVerticalStrut(16));

        // Pregunta 2
        main.add(createQuestionPanel(
            "¿Te interesa trabajar en el extranjero?",
            new JRadioButton[]{rb2Yes = new JRadioButton("Sí"),
                             rb2Sometimes = new JRadioButton("A veces"),
                             rb2No = new JRadioButton("No")},
            questionFont, labelFont
        ));
        main.add(Box.createVerticalStrut(16));


        main.add(createQuestionPanel(
            "¿Eres un profesional en tu área?",
            new JRadioButton[]{rb3Yes = new JRadioButton("Sí"),
                             rb3Sometimes = new JRadioButton("A veces"),
                             rb3No = new JRadioButton("No")},
            questionFont, labelFont
        ));
        main.add(Box.createVerticalStrut(20));

        JButton btnSubmit = new JButton("Enviar respuestas");
        btnSubmit.setFont(buttonFont);
        btnSubmit.setMaximumSize(new Dimension(200, 40));
        btnSubmit.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSubmit.addActionListener(e -> submitSurvey());
        main.add(btnSubmit);


        JScrollPane scrollPane = new JScrollPane(main);
        this.setContentPane(scrollPane);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 600);
        this.setLocationRelativeTo(null);
    }

    private JPanel createQuestionPanel(String question, JRadioButton[] buttons, Font questionFont, Font labelFont) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), question, 0, 0, questionFont));

        // ButtonGroup para que solo se pueda seleccionar una opción
        ButtonGroup group = new ButtonGroup();
        for (JRadioButton rb : buttons) {
            rb.setFont(labelFont);
            group.add(rb);
            panel.add(rb);
            panel.add(Box.createVerticalStrut(4));
        }

        return panel;
    }

    private void submitSurvey() {
        // Validar que todas las preguntas estén respondidas
        if (!isQuestion1Answered() || !isQuestion2Answered() || !isQuestion3Answered()) {
            JOptionPane.showMessageDialog(this,
                "Por favor responde todas las preguntas antes de enviar.",
                "Validación",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Construir resumen
        String summary = "=== RESUMEN DE LA ENCUESTA ===\n\n"
            + "Pregunta 1: ¿Deseas seguir una maestría?\n"
            + "Respuesta: " + getQuestion1Answer() + "\n\n"
            + "Pregunta 2: ¿Te interesa trabajar en el extranjero?\n"
            + "Respuesta: " + getQuestion2Answer() + "\n\n"
            + "Pregunta 3: ¿Eres un profesional en tu área?\n"
            + "Respuesta: " + getQuestion3Answer() + "\n";


        JOptionPane.showMessageDialog(this,
            summary,
            "Resumen de Respuestas",
            JOptionPane.INFORMATION_MESSAGE);


        clearSurvey();
    }

    private boolean isQuestion1Answered() {
        return rb1Yes.isSelected() || rb1Sometimes.isSelected() || rb1No.isSelected();
    }

    private boolean isQuestion2Answered() {
        return rb2Yes.isSelected() || rb2Sometimes.isSelected() || rb2No.isSelected();
    }

    private boolean isQuestion3Answered() {
        return rb3Yes.isSelected() || rb3Sometimes.isSelected() || rb3No.isSelected();
    }

    private String getQuestion1Answer() {
        if (rb1Yes.isSelected()) return "Sí";
        if (rb1Sometimes.isSelected()) return "A veces";
        if (rb1No.isSelected()) return "No";
        return "";
    }

    private String getQuestion2Answer() {
        if (rb2Yes.isSelected()) return "Sí";
        if (rb2Sometimes.isSelected()) return "A veces";
        if (rb2No.isSelected()) return "No";
        return "";
    }

    private String getQuestion3Answer() {
        if (rb3Yes.isSelected()) return "Sí";
        if (rb3Sometimes.isSelected()) return "A veces";
        if (rb3No.isSelected()) return "No";
        return "";
    }

    private void clearSurvey() {
        rb1Yes.setSelected(false);
        rb1Sometimes.setSelected(false);
        rb1No.setSelected(false);
        rb2Yes.setSelected(false);
        rb2Sometimes.setSelected(false);
        rb2No.setSelected(false);
        rb3Yes.setSelected(false);
        rb3Sometimes.setSelected(false);
        rb3No.setSelected(false);
    }
}

