package Finanzas;

public class Ingreso extends Movimiento {
    private String fuente;

    public Ingreso(String descripcion, double monto, Usuario responsable, String fuente) {
        super(descripcion, monto, responsable);
        this.fuente = fuente;
    }

    public String getFuente() { return fuente; }
    public String getTipo() { return "INGRESO"; }
}