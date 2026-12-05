package model;

public class ReporteResumen {
    private int totalEstancias;
    private int estanciasDisponibles;
    private double precioPromedio;
    private double ingresosReservas;

    public int getTotalEstancias() { return totalEstancias; }
    public void setTotalEstancias(int totalEstancias) { this.totalEstancias = totalEstancias; }

    public int getEstanciasDisponibles() { return estanciasDisponibles; }
    public void setEstanciasDisponibles(int estanciasDisponibles) { this.estanciasDisponibles = estanciasDisponibles; }

    public double getPrecioPromedio() { return precioPromedio; }
    public void setPrecioPromedio(double precioPromedio) { this.precioPromedio = precioPromedio; }

    public double getIngresosReservas() { return ingresosReservas; }
    public void setIngresosReservas(double ingresosReservas) { this.ingresosReservas = ingresosReservas; }
}
