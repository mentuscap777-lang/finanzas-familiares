package Finanzas;

import java.time.LocalDate;

public abstract class Movimiento {
    protected String descripcion;
    protected double monto;
    protected LocalDate fecha;
    protected Usuario responsable;

    public Movimiento(String descripcion, double monto, Usuario responsable) {
        this.descripcion = descripcion;
        this.monto = monto;
        this.responsable = responsable;
        this.fecha = LocalDate.now();
    }

    public double getMonto() { return monto; }
    public String getDescripcion() { return descripcion; }
    public abstract String getTipo();

    public String toString() {
        return "[" + getTipo() + "] " + descripcion + " - $" + monto;
    }
}