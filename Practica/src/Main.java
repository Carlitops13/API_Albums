import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Lanzar el menú principal en el hilo de despacho de Swing
        javax.swing.SwingUtilities.invokeLater(Main::showMenu);
    }

    private static void showMenu() {
        Object[] options = {
            "Formulario 1: Operaciones Matemáticas",
            "Formulario 2: Encuesta de Preguntas",
            "Formulario 3: Selección de Intereses",
            "Salir"
        };
        int choice = JOptionPane.showOptionDialog(
            null,
            "Selecciona un formulario para abrir:",
            "Menú Principal",
            JOptionPane.YES_NO_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choice == 0) {
            // Formulario 1: Operaciones Matemáticas
            Practica frame = new Practica();
            frame.setVisible(true);
        } else if (choice == 1) {
            // Formulario 2: Encuesta
            Practica2 frame = new Practica2();
            frame.setVisible(true);
        } else if (choice == 2) {
            // Formulario 3: Selección de Intereses
            Practica3 frame = new Practica3();
            frame.setVisible(true);
        }
        // Si elige "Salir" (choice == 3 o cancela), el programa termina
    }
}