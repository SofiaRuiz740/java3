package EjercicioNotas;

public class Notas {
    public double fisica;
    public double quimica;
    public double biologia;
    public double matematicas;
    public double informatica;

    public double calcularPromedio() {
        return (fisica + quimica + biologia + matematicas + informatica) / 5;
    }

    public String evaluarDesempeno() {
        double promedio = calcularPromedio();
        if (promedio < 6) {
            return "Su calificación es mala";
        } else if (promedio <= 8) {
            return "Su calificación es buena";
        } else {
            return "Su calificación es excelente, ¡Felicitaciones!";
        }
    }
}
