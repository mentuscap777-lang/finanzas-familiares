package Finanzas;

public class Main {
    public static void main(String[] args) {
        Usuario papa = new Usuario("Carlos", Rol.PADRE);
        Usuario mama = new Usuario("Ana", Rol.MADRE);

        GestorFinanzas gestor = new GestorFinanzas("Garcia");
        Presupuesto presupuesto = new Presupuesto();

        presupuesto.establecerLimite(Categoria.ALIMENTACION, 500);
        presupuesto.establecerLimite(Categoria.TRANSPORTE, 200);

        gestor.agregar(new Ingreso("Salario", 3000, papa, "Trabajo"));
        gestor.agregar(new Ingreso("Salario", 2500, mama, "Trabajo"));
        gestor.agregar(new Gasto("Supermercado", 450, mama, Categoria.ALIMENTACION, true));
        gestor.agregar(new Gasto("Gasolina", 180, papa, Categoria.TRANSPORTE, true));

        presupuesto.mostrar();
        gestor.reporte();
    }
}