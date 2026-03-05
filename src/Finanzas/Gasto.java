package Finanzas;


public class Gasto extends Movimiento {
    private Categoria categoria;
    private boolean esRecurrente;

    public Gasto(String descripcion, double monto, Usuario responsable,
                 Categoria categoria, boolean esRecurrente) {
        super(descripcion, monto, responsable);
        this.categoria = categoria;
        this.esRecurrente = esRecurrente;
    }

    public Categoria getCategoria() { return categoria; }
    public boolean isEsRecurrente() { return esRecurrente; }
    public String getTipo() { return "GASTO"; }
}
