//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Probar año inválido
        try {
            Vehiculo v1 = new Auto("Ford", "P", 1800, 25000);
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: (AÑO Invalido):  " + e.getMessage());
        }

        // Probar precio negativo
        try {
            Vehiculo v2 = new Moto("Yamaha", "FZ", 2020, -5000, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR (precio inválido): " + e.getMessage());
        }

        // Crear concesionaria
        Concesionaria concesionaria = new Concesionaria();

        // Probar calcular impuestos con lista vacía
        try {
            concesionaria.calcularTotalImpuestos();
        } catch (IllegalStateException e) {
            System.out.println("ERROR (lista vacía): " + e.getMessage());
        }

        // Crear vehículos válidos
        Vehiculo a1 = new Auto("Toyota", "Corolla", 2020, 15000);
        Vehiculo a2 = new Auto("Honda", "Civic", 2023, 20000, 2);

        Vehiculo m1 = new Moto("Zanella", "RX150", 2022, 3000, 150);
        Vehiculo m2 = new Moto("Kawasaki", "Ninja 400", 2024, 8000, 400);

        Vehiculo c1 = new Camion("Volvo", "FH", 2019, 90000, 20);
        Vehiculo c2 = new Camion("Scania", "R450", 2021, 120000, 25);

        // Agregar al inventario
        concesionaria.agregarVehiculo(a1);
        concesionaria.agregarVehiculo(a2);
        concesionaria.agregarVehiculo(m1);
        concesionaria.agregarVehiculo(m2);
        concesionaria.agregarVehiculo(c1);
        concesionaria.agregarVehiculo(c2);

        // Calcular impuestos
        double totalImpuestos = concesionaria.calcularTotalImpuestos();
        System.out.println("\nTotal de impuestos: $" + totalImpuestos);

        // Ordenar por precio y mostrar
        concesionaria.ordenarPorPrecio();
        System.out.println("\nVehículos ordenados por precio:");
        for (Vehiculo v : concesionaria.getInventario()) {
            System.out.println(v);
        }

        // Mostrar vehículo más caro
        System.out.println("\nVehículo más caro:");
        System.out.println(concesionaria.obtenerVehiculoMasCaro());
    }
}
