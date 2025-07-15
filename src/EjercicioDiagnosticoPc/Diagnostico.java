package EjercicioDiagnosticoPc;

public class Diagnostico {
    public String revisarEstado(boolean pita, boolean gira) {
        if (pita && gira) {
            return "Póngase en contacto con el técnico de apoyo.";
        } else if (pita && !gira) {
            return "Verificar contactos de la unidad.";
        } else if (!pita && !gira) {
            return "Traiga la computadora para repararla en la central.";
        } else if (!pita && gira) {
            return "Compruebe las conexiones de altavoces.";
        } else {
            return "Estado desconocido.";
        }
    }
}
