package EjercicioCeluMovil;

import java.util.Scanner;

public class MainCelu {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        CeluMovil cliente = new CeluMovil();

        System.out.print("Ingrese su operador (Tigo, Claro o Movistar): ");
        String operador = entrada.nextLine();

        System.out.print("Ingrese la cantidad de minutos internacionales usados: ");
        int minutos = entrada.nextInt();

        int total = cliente.calcularTotal(operador, minutos);

        System.out.println("El total a pagar por el plan de " + operador + " es: $" + total);

        entrada.close();
    }
}