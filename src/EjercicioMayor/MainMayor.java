package EjercicioMayor;

import java.util.Scanner;

public class MainMayor {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Mayor comparador = new Mayor();

        System.out.print("Ingrese el primer número: ");
        int num1 = entrada.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int num2 = entrada.nextInt();

        System.out.print("Ingrese el tercer número: ");
        int num3 = entrada.nextInt();

        int mayor = comparador.encontrarMayor(num1, num2, num3);

        System.out.println("El número mayor es: " + mayor);

        entrada.close();
    }
}

