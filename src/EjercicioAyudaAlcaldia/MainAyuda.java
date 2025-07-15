package EjercicioAyudaAlcaldia;

import java.util.Scanner;

public class MainAyuda {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Ayuda persona = new Ayuda();

        System.out.print("Ingrese el género (femenino o masculino): ");
        persona.genero = entrada.nextLine();

        System.out.print("Ingrese la edad: ");
        persona.edad = entrada.nextInt();

        int valorRecibido = persona.calcularAyuda();

        System.out.println("El valor de la ayuda mensual es: $" + valorRecibido);

        entrada.close();
    }
}

