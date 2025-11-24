public abstract class Vehiculo implements Comparable<Vehiculo> {
    private String marca;
    private String modelo;
    private int anio;
    private double precio;

    public Vehiculo(String marca, String modelo, int anio, double precio) {

        if (marca == null || marca.isEmpty()) {
            throw new IllegalArgumentException("La marca no puede ser null ni vacía.");
        }

        if (modelo == null || modelo.isEmpty()) {
            throw new IllegalArgumentException("El modelo no puede ser null ni vacío.");
        }

        if (anio < 1900 || anio > 2025) {
            throw new IllegalArgumentException("El año debe estar entre 1900 y 2025.");
        }

        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
        }

        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public abstract double calcularImpuestoCirculacion();



    @Override
    public String toString() {
        return "Vehiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                ", precio=" + precio +
                '}';
    }

    @Override
    public int compareTo(Vehiculo v) {
        return Double.compare(this.getPrecio(), v.getPrecio());
    }

}
