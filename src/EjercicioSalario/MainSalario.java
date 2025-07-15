package EjercicioSalario;
import java.util.Scanner;
public class MainSalario {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Salario empleado = new Salario();

        System.out.print("Ingrese su nombre: ");
        empleado.nombre = entrada.nextLine();

        System.out.print("Ingrese el número de horas trabajadas: ");
        empleado.numeroHoras = entrada.nextInt();

        int salarioTotal = empleado.calcularTotalSalario();

        System.out.println("Señor " + empleado.nombre + " el número de horas es " +
                empleado.numeroHoras + " y su salario equivale a $" + salarioTotal);

        entrada.close();
    }
}




