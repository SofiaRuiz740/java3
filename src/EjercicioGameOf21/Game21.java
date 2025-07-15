package EjercicioGameOf21;
public class Game21 {
    public int carta1;
    public int carta2;
    public int carta3;

    public int calcularTotal(boolean mostrarTercera) {
        if (mostrarTercera) {
            return carta1 + carta2 + carta3;
        } else {
            return carta1 + carta2;
        }
    }
}

