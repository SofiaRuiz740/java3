package EjercicioFotocopias;

import javax.swing.JOptionPane;

public class MainFotocopias {
    public static void main(String[] args) {
        Fotocopias impresora = new Fotocopias();

        String input = JOptionPane.showInputDialog("Ingrese el número de copias a imprimir:");
        int cantidad = Integer.parseInt(input);

        if (cantidad < 0) {
            JOptionPane.showMessageDialog(null, "La cantidad no puede ser negativa.");
        } else {
            int precioPorCopia = impresora.calcularPrecioPorCopia(cantidad);
            int total = impresora.calcularTotal(cantidad);

            JOptionPane.showMessageDialog(null,
                    "Precio por copia: $" + precioPorCopia + "\n" +
                            "Total a pagar: $" + total);
        }
    }
}
