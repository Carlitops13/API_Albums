import javax.swing.*;
import java.awt.event.*;

public class Practica extends JFrame {
    private JPanel panelMain;
    private JTextField tfValue1;
    private JTextField tfValue2;
    private JTextField tfResult;
    private JButton btnSum;
    private JButton btnSub;
    private JButton btnMul;
    private JButton btnDiv;

    public Practica() {
        super("Formulario 1 — Operaciones Matemáticas");
        setContentPane(panelMain);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);

        // Enlazar manejadores de eventos
        btnSum.addActionListener(e -> btnSumActionPerformed());
        btnSub.addActionListener(e -> btnSubActionPerformed());
        btnMul.addActionListener(e -> btnMulActionPerformed());
        btnDiv.addActionListener(e -> btnDivActionPerformed());

        // Enter en campos realiza suma por defecto
        ActionListener enterAction = e -> calculate('+');
        tfValue1.addActionListener(enterAction);
        tfValue2.addActionListener(enterAction);
    }

    private void btnSumActionPerformed() {
        calculate('+');
    }

    private void btnSubActionPerformed() {
        calculate('-');
    }

    private void btnMulActionPerformed() {
        calculate('*');
    }

    private void btnDivActionPerformed() {
        calculate('/');
    }

    private void calculate(char op) {
        Double[] vals = parseInputs();
        if (vals == null) return; // error mostrado en parseInputs

        double a = vals[0];
        double b = vals[1];
        double res;
        switch (op) {
            case '+': res = a + b; break;
            case '-': res = a - b; break;
            case '*': res = a * b; break;
            case '/':
                if (b == 0) {
                    showError("Error: División por cero no permitida.");
                    return;
                }
                res = a / b; break;
            default: return;
        }

        // Mostrar resultado con formato amigable (sin .0 si es entero)
        if (Math.floor(res) == res) {
            tfResult.setText(String.format("%d", (long) res));
        } else {
            tfResult.setText(String.format("%.6f", res).replaceAll("0+$", "").replaceAll("\\.$", ""));
        }
    }

    private Double[] parseInputs() {
        String s1 = tfValue1.getText().trim();
        String s2 = tfValue2.getText().trim();
        if (s1.isEmpty() || s2.isEmpty()) {
            showError("Por favor ingrese ambos valores numéricos.");
            return null;
        }
        try {
            double a = Double.parseDouble(s1);
            double b = Double.parseDouble(s2);
            return new Double[]{a, b};
        } catch (NumberFormatException ex) {
            showError("Los valores deben ser numéricos válidos (ej: 12, 3.5). Use punto para decimales.");
            return null;
        }
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
