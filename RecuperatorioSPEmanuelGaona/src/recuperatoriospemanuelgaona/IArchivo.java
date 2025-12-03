package recuperatoriospemanuelgaona;

import java.io.IOException;
import java.util.List;

public interface IArchivo<T> {

    void guardar(String ruta, List<T> lista) throws IOException;

    List<T> leer(String ruta) throws IOException;
}
