package Finanzas;


import java.util.ArrayList;
import java.util.List;

public class GestorFinanzas {
    private List<Movimiento> movimientos = new ArrayList<>();
    private String familia;

    public GestorFinanzas(String familia) { this.familia = familia; }

    public void agregar(Movimiento m) { movimientos.add(m); }

    public double totalIngresos() {
        return movimientos.stream().filter(m -> m instanceof Ingreso)
                .mapToDouble(Movimiento::getMonto).sum();
    }

    public double totalGastos() {
        return movimientos.stream().filter(m -> m instanceof Gasto)
                .mapToDouble(Movimiento::getMonto).sum();
    }

    public void reporte() {
        System.out.println("=== FAMILIA: " + familia + " ===");
        movimientos.forEach(System.out::println);
        System.out.println("Ingresos: $" + totalIngresos());
        System.out.println("Gastos:   $" + totalGastos());
        System.out.println("Balance:  $" + (totalIngresos() - totalGastos()));
    }
}