import javax.swing.*;
import java.awt.*;

public class Practica3 extends JFrame {
    private JCheckBox cbProgramming;
    private JCheckBox cbNetworks;
    private JCheckBox cbDatabase;
    private JCheckBox cbDesign;
    private JCheckBox cbSecurity;
    private JLabel resultLabel;

    public Practica3() {
        super("Formulario 3 — Selección de Intereses");
        initComponents();
    }

    private void initComponents() {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        Font titleFont = new Font("Segoe UI", Font.BOLD, 16);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 13);
        Font buttonFont = new Font("Segoe UI", Font.PLAIN, 14);


        JPanel main = new JPanel();
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Seleccione sus intereses o preferencias");
        titleLabel.setFont(titleFont);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        main.add(titleLabel);
        main.add(Box.createVerticalStrut(20));


        JPanel checkboxPanel = new JPanel();
        checkboxPanel.setLayout(new BoxLayout(checkboxPanel, BoxLayout.Y_AXIS));
        checkboxPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            "Áreas de Interés",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 12)
        ));


        cbProgramming = new JCheckBox("Programación");
        cbNetworks = new JCheckBox("Redes");
        cbDatabase = new JCheckBox("Base de Datos");
        cbDesign = new JCheckBox("Diseño");
        cbSecurity = new JCheckBox("Seguridad Informática");

        // Configurar fuente de checkboxes
        for (JCheckBox cb : new JCheckBox[]{cbProgramming, cbNetworks, cbDatabase, cbDesign, cbSecurity}) {
            cb.setFont(labelFont);
            cb.setAlignmentX(Component.LEFT_ALIGNMENT);
            cb.setFocusPainted(false);
            checkboxPanel.add(cb);
            checkboxPanel.add(Box.createVerticalStrut(8));
        }

        main.add(checkboxPanel);
        main.add(Box.createVerticalStrut(20));

        // Panel de botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnProcess = new JButton("Procesar selección");
        btnProcess.setFont(buttonFont);
        btnProcess.setPreferredSize(new Dimension(180, 40));
        btnProcess.setMaximumSize(new Dimension(180, 40));
        btnProcess.addActionListener(e -> processSelection());

        JButton btnClear = new JButton("Limpiar");
        btnClear.setFont(buttonFont);
        btnClear.setPreferredSize(new Dimension(120, 40));
        btnClear.setMaximumSize(new Dimension(120, 40));
        btnClear.addActionListener(e -> clearSelection());

        buttonPanel.add(btnProcess);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(btnClear);

        main.add(buttonPanel);
        main.add(Box.createVerticalStrut(20));


        resultLabel = new JLabel("Esperando selección...");
        resultLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        resultLabel.setForeground(new Color(100, 100, 100));
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        main.add(resultLabel);


        JScrollPane scrollPane = new JScrollPane(main);
        this.setContentPane(scrollPane);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 550);
        this.setLocationRelativeTo(null);
    }

    private void processSelection() {

        StringBuilder selected = new StringBuilder();
        int count = 0;

        if (cbProgramming.isSelected()) {
            selected.append("• Programación\n");
            count++;
        }
        if (cbNetworks.isSelected()) {
            selected.append("• Redes\n");
            count++;
        }
        if (cbDatabase.isSelected()) {
            selected.append("• Base de Datos\n");
            count++;
        }
        if (cbDesign.isSelected()) {
            selected.append("• Diseño\n");
            count++;
        }
        if (cbSecurity.isSelected()) {
            selected.append("• Seguridad Informática\n");
            count++;
        }


        if (count == 0) {
            JOptionPane.showMessageDialog(this,
                "Por favor selecciona al menos un área de interés.",
                "Validación",
                JOptionPane.WARNING_MESSAGE);
            resultLabel.setText("Sin selección");
            resultLabel.setForeground(new Color(200, 0, 0));
            return;
        }


        String message = "=== RESUMEN DE SELECCIÓN ===\n\n"
            + "Áreas de interés seleccionadas (" + count + "):\n\n"
            + selected
            + "\n¡Tus intereses han sido registrados correctamente!";

        JOptionPane.showMessageDialog(this,
            message,
            "Resultado de la Selección",
            JOptionPane.INFORMATION_MESSAGE);

        // Actualizar label de resultado
        resultLabel.setText("✓ " + count + " área(s) seleccionada(s)");
        resultLabel.setForeground(new Color(0, 128, 0));
    }

    private void clearSelection() {
        cbProgramming.setSelected(false);
        cbNetworks.setSelected(false);
        cbDatabase.setSelected(false);
        cbDesign.setSelected(false);
        cbSecurity.setSelected(false);
        resultLabel.setText("Esperando selección...");
        resultLabel.setForeground(new Color(100, 100, 100));
    }
}

