package EjercicioGimnasio;

public class Gimnasio {
    public int calcularCosto(int opcion) {
        if (opcion == 1) {
            return 18000;
        } else if (opcion == 2) {
            return 35000;
        } else if (opcion == 3) {
            return 86000;
        } else {
            return -1; // opción inválida
        }
    }
}
