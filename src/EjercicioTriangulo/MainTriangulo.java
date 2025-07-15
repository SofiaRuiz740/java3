
package EjercicioTriangulo;

import javax.swing.JOptionPane;

public class MainTriangulo {
    public static void main(String[] args) {
        Triangulo verificador = new Triangulo();

        int angulo1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el primer ángulo:"));
        int angulo2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo ángulo:"));
        int angulo3 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el tercer ángulo:"));

        boolean valido = verificador.esValido(angulo1, angulo2, angulo3);

        if (valido) {
            JOptionPane.showMessageDialog(null, "¡Los ángulos forman un triángulo válido!");
        } else {
            JOptionPane.showMessageDialog(null, " Los ángulos no forman un triángulo válido.");
        }
    }
}

