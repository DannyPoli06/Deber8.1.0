import java.util.ArrayList;
import java.util.Collections;

public class Concesionaria {
    private ArrayList<Vehiculo> inventario;

    public Concesionaria() {
        this.inventario = new ArrayList<>();
    }

    public Concesionaria(ArrayList<Vehiculo> inventario) {
        this.inventario = inventario;
    }

    public ArrayList<Vehiculo> getInventario() {
        return inventario;
    }

    public void setInventario(ArrayList<Vehiculo> inventario) {
        this.inventario = inventario;
    }

    // Agregar vehículo
    public void agregarVehiculo(Vehiculo v) {
        if (v == null) {
            throw new NullPointerException("El vehículo no puede ser null.");
        }
        inventario.add(v);
    }

    // Calcular total de impuestos
    public double calcularTotalImpuestos() {
        if (inventario.isEmpty()) {
            throw new IllegalStateException("No hay vehículos en el inventario.");
        }

        double total = 0;
        for (Vehiculo v : inventario) {
            total += v.calcularImpuestoCirculacion();
        }
        return total;
    }

    // Obtener vehículo más caro
    public Vehiculo obtenerVehiculoMasCaro() {
        if (inventario.isEmpty()) {
            throw new IllegalStateException("Inventario vacío, no hay vehículo más caro.");
        }

        Vehiculo masCaro = inventario.get(0);
        for (Vehiculo v : inventario) {
            if (v.getPrecio() > masCaro.getPrecio()) {
                masCaro = v;
            }
        }
        return masCaro;
    }

    // Ordenar por precio
    public void ordenarPorPrecio() {
        Collections.sort(inventario);
    }
}
