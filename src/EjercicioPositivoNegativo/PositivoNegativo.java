package EjercicioPositivoNegativo;
public class PositivoNegativo {
    public int numero;

    public String evaluarNumero() {
        if (this.numero > 0) {
            return "positivo";
        } else if (this.numero < 0) {
            return "negativo";
        } else {
            return "cero";
        }
    }
}

