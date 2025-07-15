package EjercicioFotocopias;

public class Fotocopias {
    public int calcularPrecioPorCopia(int cantidad) {
        if (cantidad >= 0 && cantidad <= 499) {
            return 120;
        } else if (cantidad <= 749) {
            return 100;
        } else if (cantidad <= 999) {
            return 80;
        } else {
            return 50;
        }
    }

    public int calcularTotal(int cantidad) {
        int precio = calcularPrecioPorCopia(cantidad);
        return precio * cantidad;
    }
}

