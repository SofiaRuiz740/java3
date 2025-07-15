package EjercicioAutoDefectuoso;

public class Auto {
    public boolean esDefectuoso(int modelo) {
        // Modelos defectuosos conocidos
        if (
                modelo == 119 ||
                        modelo == 179 ||
                        (modelo >= 189 && modelo <= 195) ||
                        modelo == 221 ||
                        modelo == 780
        ) {
            return true;
        } else {
            return false;
        }
    }
}
