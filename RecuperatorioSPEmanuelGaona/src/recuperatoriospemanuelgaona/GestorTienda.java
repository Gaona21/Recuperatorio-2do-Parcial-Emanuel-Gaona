package recuperatoriospemanuelgaona;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestorTienda {

    private List<Producto> listaProductos;
    private GestorJson gestorJson;
    private final String RUTA_JSON = "productos.json";

    public GestorTienda() {
        this.gestorJson = new GestorJson();
        this.listaProductos = new ArrayList<>();

        try {
            this.listaProductos = gestorJson.leer(RUTA_JSON);
        } catch (IOException e) {
            this.listaProductos = new ArrayList<>();
        }
    }

    public List<Producto> getListaProductos() {
        return new ArrayList<>(this.listaProductos);
    }

    private void guardarCambios() throws IOException {
        gestorJson.guardar(RUTA_JSON, listaProductos);
    }

    public void agregarProducto(Producto nuevo) throws ProductoDuplicadoException, IOException {
        if (listaProductos.contains(nuevo)) {
            throw new ProductoDuplicadoException("El producto ya existe.");
        }

        listaProductos.add(nuevo);
        this.guardarCambios();
    }

    public void eliminarProducto(Producto p) throws IOException {
        if (listaProductos.remove(p)) {
            this.guardarCambios();
        }
    }

    public void modificarProducto(Producto pViejo, Producto pNuevo) throws IOException {
        int indice = listaProductos.indexOf(pViejo);
        
        if (indice != -1) {
            listaProductos.set(indice, pNuevo);
            this.guardarCambios();
        }
    }

    public List<Producto> filtrarProximosAVencer() {
        List<Producto> listaFiltrada = new ArrayList<>();
        
        LocalDate fechaLimite = LocalDate.now().plusDays(60);

        for (Producto p : listaProductos) {
            
            String fechaTexto = p.getFechaVencimiento();
            LocalDate fechaProd = LocalDate.parse(fechaTexto);

            if (fechaProd.isBefore(fechaLimite) || fechaProd.equals(fechaLimite)) {
                listaFiltrada.add(p);
            }
        }
        return listaFiltrada;
    }
}