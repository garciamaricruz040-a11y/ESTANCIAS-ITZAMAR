package model;

public class Estancia {
    private int id;
    private String nombre;
    private String ubicacion;
    private double precioNoche;
    private int capacidad;
    private boolean disponible;

    public Estancia() {
    }

    public Estancia(int id, String nombre, String ubicacion, double precioNoche, int capacidad, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.precioNoche = precioNoche;
        this.capacidad = capacidad;
        this.disponible = disponible;
    }

    public Estancia(String nombre, String ubicacion, double precioNoche, int capacidad, boolean disponible) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.precioNoche = precioNoche;
        this.capacidad = capacidad;
        this.disponible = disponible;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public double getPrecioNoche() { return precioNoche; }
    public void setPrecioNoche(double precioNoche) { this.precioNoche = precioNoche; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
