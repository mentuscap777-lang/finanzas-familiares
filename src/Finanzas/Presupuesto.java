package Finanzas;

import java.util.HashMap;
import java.util.Map;

public class Presupuesto {
    private Map<Categoria, Double> limites = new HashMap<>();

    public void establecerLimite(Categoria categoria, double monto) {
        limites.put(categoria, monto);
    }

    public double getLimite(Categoria categoria) {
        return limites.getOrDefault(categoria, 0.0);
    }

    public void mostrar() {
        System.out.println("=== PRESUPUESTO ===");
        limites.forEach((c, m) -> System.out.println(c + ": $" + m));
    }

}