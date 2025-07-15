package EjercicioSandwichOrder;

public class SandwichOrder {
    public int calcularTotal(String tamaño, boolean tocineta, boolean jalapeño, boolean pavo, boolean queso) {
        int total = 0;

        if (tamaño.equalsIgnoreCase("pequeño")) {
            total = 6000;
        } else if (tamaño.equalsIgnoreCase("grande")) {
            total = 12000;
        }

        if (tocineta) {
            total += 3000;
        }

        if (pavo) {
            total += 3000;
        }

        if (queso) {
            total += 2500;
        }

        // Jalapeño es gratis, no se suma nada

        return total;
    }
}

