package excepciones;

public class AtraccionExistenteException extends Exception {
    private static final long serialVersionUID = 1L;
    public AtraccionExistenteException(String mensaje) { super(mensaje); }
}
