package EjercicioGameOf21;

import java.util.Scanner;
import java.util.Random;

public class MainGame21 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random aleatorio = new Random();

        Game21 usuario = new Game21();
        Game21 maquina = new Game21();

        usuario.carta1 = aleatorio.nextInt(10) + 1;
        usuario.carta2 = aleatorio.nextInt(10) + 1;
        usuario.carta3 = aleatorio.nextInt(10) + 1;

        maquina.carta1 = aleatorio.nextInt(10) + 1;
        maquina.carta2 = aleatorio.nextInt(10) + 1;
        maquina.carta3 = aleatorio.nextInt(10) + 1;

        System.out.println("Tus dos primeras cartas son: " + usuario.carta1 + " y " + usuario.carta2);

        System.out.print("Presiona 'A' para revelar tu tercera carta: ");
        String opcion = entrada.next();

        boolean revelar = opcion.equalsIgnoreCase("A");

        int totalUsuario = usuario.calcularTotal(revelar);
        int totalMaquina = maquina.calcularTotal(true);

        System.out.println("\nTu total es: " + totalUsuario);
        System.out.println("La computadora tenía: " + maquina.carta1 + ", " + maquina.carta2 + ", " + maquina.carta3);
        System.out.println("Total de la computadora: " + totalMaquina);

        if (totalUsuario > 21 && totalMaquina > 21) {
            System.out.println("Ambos se pasaron de 21. No hay ganador.");
        } else if (totalUsuario > 21) {
            System.out.println("Te pasaste de 21. Gana la computadora.");
        } else if (totalMaquina > 21) {
            System.out.println("La computadora se pasó de 21. ¡Tú ganas!");
        } else if (totalUsuario > totalMaquina) {
            System.out.println("¡Tú ganas!");
        } else if (totalUsuario < totalMaquina) {
            System.out.println("Gana la computadora.");
        } else {
            System.out.println("Empate.");
        }

        entrada.close();
    }
}
