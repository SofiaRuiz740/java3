package EjercicioParImpar;

import javax.swing.JOptionPane;

public class MainParImpar {
    public static void main(String[] args) {
        ParImpar n = new ParImpar();

        String entrada = JOptionPane.showInputDialog("Ingrese un número:");
        n.numero = Integer.parseInt(entrada);

        String resultado = n.verificar();

        JOptionPane.showMessageDialog(null, "El número " + n.numero + " es " + resultado + ".");
    }
}

