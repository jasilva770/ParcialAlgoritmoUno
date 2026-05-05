// Excepción específica para errores de pre-condición de la Pila.

public class PilaVaciaException extends RuntimeException {
    public PilaVaciaException(String mensaje) {
        super(mensaje);
    }
}
