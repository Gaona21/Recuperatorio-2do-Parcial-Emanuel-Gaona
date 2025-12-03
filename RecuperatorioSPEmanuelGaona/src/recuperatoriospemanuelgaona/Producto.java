package recuperatoriospemanuelgaona;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class Producto implements Serializable {

    private String nombre;
    private String concentracion;
    private String fechaVencimiento;

    public Producto() {
    }

    public Producto(String nombre, String concentracion, String fechaVencimiento) throws ProductoVencidoException {
        this.nombre = nombre;
        this.concentracion = concentracion;

        LocalDate fecha = LocalDate.parse(fechaVencimiento);

        if (fecha.isBefore(LocalDate.now())) {
            throw new ProductoVencidoException("El producto ya esta vencido.");
        }
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getConcentracion() {
        return concentracion;
    }

    public void setConcentracion(String concentracion) {
        this.concentracion = concentracion;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Producto)) {
            return false;
        }
        final Producto other = (Producto) obj;
        if (!Objects.equals(this.nombre, other.nombre)) {
            return false;
        }
        if (!Objects.equals(this.concentracion, other.concentracion)) {
            return false;
        }
        return Objects.equals(this.fechaVencimiento, other.fechaVencimiento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, concentracion, fechaVencimiento);
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Nombre: " + this.nombre + " - Concentracion: " + this.concentracion + " - Vencimiento: " + this.fechaVencimiento;
    }
}
