package EjercicioGimnasio;

import javax.swing.JOptionPane;

public class MainGimnasio {
    public static void main(String[] args) {
        Gimnasio cliente = new Gimnasio();

        String input = JOptionPane.showInputDialog(
                "Seleccione el tipo de mensualidad:\n" +
                        "1. 15 días - $18.000\n" +
                        "2. 30 días - $35.000\n" +
                        "3. 3 meses - $86.000\n\n" +
                        "Ingrese el número de opción:"
        );

        int opcion = Integer.parseInt(input);

        int costo = cliente.calcularCosto(opcion);

        if (costo != -1) {
            JOptionPane.showMessageDialog(null, "El costo que debe pagar es: $" + costo);
        } else {
            JOptionPane.showMessageDialog(null, "Opción no válida.");
        }
    }
}
