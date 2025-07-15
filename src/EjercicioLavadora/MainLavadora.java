package EjercicioLavadora;

import java.util.Scanner;

public class MainLavadora {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Lavadora alquiler = new Lavadora();

        System.out.print("Digite el tipo de lavadora (1 = grande, 2 = pequeña): ");
        alquiler.tipoLavadora = entrada.nextInt();

        System.out.print("Digite la cantidad de lavadoras: ");
        alquiler.cantidad = entrada.nextInt();

        System.out.print("Digite la cantidad de horas de alquiler: ");
        alquiler.horas = entrada.nextInt();

        double total = alquiler.calcularTotalConDescuento();

        System.out.println("El valor total a pagar es: $" + total);

        entrada.close();
    }
}

