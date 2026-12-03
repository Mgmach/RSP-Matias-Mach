package persistencia;

import excepciones.AtraccionExistenteException;
import excepciones.AtraccionInvalidaException;
import java.io.IOException;
import java.util.List;

public interface Crud<T> {
    void agregar(T elemento) throws AtraccionExistenteException, AtraccionInvalidaException, IOException;
    void modificar(T anterior, T nuevo) throws AtraccionExistenteException, AtraccionInvalidaException, IOException;
    void eliminar(T elemento) throws IOException;
    List<T> listar();
}
