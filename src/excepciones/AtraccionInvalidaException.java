package excepciones;

public class AtraccionInvalidaException extends Exception {
    private static final long serialVersionUID = 1L;
    public AtraccionInvalidaException(String mensaje) { super(mensaje); }
}
