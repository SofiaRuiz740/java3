package EjercicioSalario;

public class Salario {

    public String nombre = "Maithe";
    public int numeroHoras = 12;

    public int calcularPrecioHoras() {
        if (this.numeroHoras >= 1 && this.numeroHoras <= 10) {
            return 30000;
        } else {
            return 33000;
        }
    }

    public int calcularTotalSalario() {
        return this.calcularPrecioHoras() * this.numeroHoras;
    }
}
