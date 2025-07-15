package EjercicioDiagnosticoPc;

import java.util.Scanner;

public class MainDiagnostico {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Diagnostico pc = new Diagnostico();

        System.out.print("¿La computadora emite un pitido al encender? (si/no): ");
        String respuestaPitido = entrada.nextLine();
        boolean pita = respuestaPitido.equalsIgnoreCase("si");

        System.out.print("¿El disco duro gira al encender? (si/no): ");
        String respuestaGiro = entrada.nextLine();
        boolean gira = respuestaGiro.equalsIgnoreCase("si");

        String resultado = pc.revisarEstado(pita, gira);
        System.out.println("Diagnóstico: " + resultado);

        entrada.close();
    }
}

