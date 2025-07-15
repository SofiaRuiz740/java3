package EjercicioNotas;

import javax.swing.JOptionPane;

public class MainNotas {
    public static void main(String[] args) {
        Notas n = new Notas();

        n.fisica = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota de Física:"));
        n.quimica = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota de Química:"));
        n.biologia = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota de Biología:"));
        n.matematicas = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota de Matemáticas:"));
        n.informatica = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota de Informática:"));

        double promedio = n.calcularPromedio();
        String resultado = n.evaluarDesempeno();

        JOptionPane.showMessageDialog(null, "Promedio: " + promedio + "\nCalificación: " + resultado);
    }
}

