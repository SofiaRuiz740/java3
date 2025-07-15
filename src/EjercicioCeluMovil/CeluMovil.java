package EjercicioCeluMovil;

public class CeluMovil {
    public int calcularTotal(String operador, int minutos) {
        int cargoFijo = 0;
        int valorMinuto = 0;
        int paqueteDatos = 0;

        if (operador.equalsIgnoreCase("tigo")) {
            cargoFijo = 45000;
            valorMinuto = 200;
            paqueteDatos = 12000;
        } else if (operador.equalsIgnoreCase("claro")) {
            cargoFijo = 30000;
            valorMinuto = 100;
            paqueteDatos = 18000;
        } else if (operador.equalsIgnoreCase("movistar")) {
            cargoFijo = 40000;
            valorMinuto = 250;
            paqueteDatos = 8000;
        }

        int total = cargoFijo + (valorMinuto * minutos) + paqueteDatos;
        return total;
    }
}

