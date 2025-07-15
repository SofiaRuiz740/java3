package EjercicioAyudaAlcaldia;

public class Ayuda {
    public String genero;
    public int edad;

    public int calcularAyuda() {
        if (genero.equalsIgnoreCase("femenino")) {
            if (edad > 50) {
                return 120000;
            } else if (edad >= 30 && edad <= 50) {
                return 100000;
            } else {
                return 0;
            }
        } else if (genero.equalsIgnoreCase("masculino")) {
            return 40000;
        } else {
            return 0;
        }
    }
}
