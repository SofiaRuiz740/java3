package EjercicioSandwichOrder;

import java.util.Scanner;

public class MainSandwich {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        SandwichOrder pedido = new SandwichOrder();

        System.out.print("¿Deseas tu sandwich tamaño pequeño o grande?: ");
        String tamaño = entrada.nextLine();

        System.out.print("¿Desea tocineta? (si/no): ");
        boolean tocineta = entrada.nextLine().equalsIgnoreCase("si");

        System.out.print("¿Desea jalapeño? (si/no): ");
        boolean jalapeño = entrada.nextLine().equalsIgnoreCase("si");

        System.out.print("¿Desea pavo? (si/no): ");
        boolean pavo = entrada.nextLine().equalsIgnoreCase("si");

        System.out.print("¿Desea queso? (si/no): ");
        boolean queso = entrada.nextLine().equalsIgnoreCase("si");

        int total = pedido.calcularTotal(tamaño, tocineta, jalapeño, pavo, queso);

        System.out.println("El total a pagar por el sándwich es: $" + total);

        entrada.close();
    }
}
