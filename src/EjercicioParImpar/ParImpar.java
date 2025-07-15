package EjercicioParImpar;

public class ParImpar {
    public int numero;

    public String verificar() {
        if (this.numero % 2 == 0) {
            return "par";
        } else {
            return "impar";
        }
    }
}

