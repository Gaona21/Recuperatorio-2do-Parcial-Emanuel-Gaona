package recuperatoriospemanuelgaona;

public class ProductoEcologico extends Producto {

    private String etiquetaEcologica;

    public ProductoEcologico(String nombre, String concentracion, String fechaVencimiento, String etiquetaEcologica) throws ProductoVencidoException {
        super(nombre, concentracion, fechaVencimiento);
        this.etiquetaEcologica = etiquetaEcologica;
    }

    public ProductoEcologico() {
    }

    public String getEtiquetaEcologica() {
        return etiquetaEcologica;
    }

    public void setEtiquetaEcologica(String etiquetaEcologica) {
        this.etiquetaEcologica = etiquetaEcologica;
    }

    @Override
    public String getTipo() {
        return "Ecológico";
    }

    @Override
    public String toString() {
        return super.toString() + " - Etiqueta: " + etiquetaEcologica;
    }
}
