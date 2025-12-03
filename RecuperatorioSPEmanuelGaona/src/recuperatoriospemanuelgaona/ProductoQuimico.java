package recuperatoriospemanuelgaona;

public class ProductoQuimico extends Producto {

    private String tipoAdvertencia;

    public ProductoQuimico(String nombre, String concentracion, String fechaVencimiento, String tipoAdvertencia) throws ProductoVencidoException {
        super(nombre, concentracion, fechaVencimiento);
        this.tipoAdvertencia = tipoAdvertencia;
    }

    public ProductoQuimico() {
    }

    public String getTipoAdvertencia() {
        return tipoAdvertencia;
    }

    public void setTipoAdvertencia(String tipoAdvertencia) {
        this.tipoAdvertencia = tipoAdvertencia;
    }

    @Override
    public String getTipo() {
        return "Químico";
    }

    @Override
    public String toString() {
        return super.toString() + " - Advertencia: " + tipoAdvertencia;
    }
}
