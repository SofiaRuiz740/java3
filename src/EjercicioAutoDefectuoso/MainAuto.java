package EjercicioAutoDefectuoso;

import java.util.Scanner;

public class MainAuto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Auto verificador = new Auto();

        System.out.print("Ingrese el número de modelo de su automóvil: ");
        int modelo = entrada.nextInt();

        boolean defectuoso = verificador.esDefectuoso(modelo);

        if (defectuoso) {
            System.out.println("El automóvil está defectuoso, debe llevarlo a garantía.");
        } else {
            System.out.println("Su automóvil no está defectuoso.");
        }

        entrada.close();
    }
}

