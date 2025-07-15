package EjercicioLavadora;

public class Lavadora {
    public int tipoLavadora;
    public int cantidad;
    public int horas;

    public int calcularPrecioPorHora() {
        if (this.tipoLavadora == 1) {
            return 4000;
        } else {
            return 3000;
        }
    }

    public int calcularTotalSinDescuento() {
        return this.calcularPrecioPorHora() * this.horas * this.cantidad;
    }

    public double calcularTotalConDescuento() {
        int total = this.calcularTotalSinDescuento();
        if (this.cantidad > 3) {
            return total - (total * 0.03);
        } else {
            return total;
        }
    }
}
