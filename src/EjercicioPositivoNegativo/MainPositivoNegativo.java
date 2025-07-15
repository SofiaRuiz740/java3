package EjercicioPositivoNegativo;
import java.util.Scanner;

public class MainPositivoNegativo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        PositivoNegativo numeroEvaluado = new PositivoNegativo();

        System.out.print("Ingrese un número: ");
        numeroEvaluado.numero = entrada.nextInt();

        String resultado = numeroEvaluado.evaluarNumero();

        System.out.println("El número " + numeroEvaluado.numero + " es " + resultado + ".");

        entrada.close();
    }
}
