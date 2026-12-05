package model;

public class Reserva {
    private int id;
    private int estanciaId;
    private String nombreEstancia;
    private String huespedNombre;
    private int noches;
    private double total;

    public Reserva() {
    }

    public Reserva(int estanciaId, String huespedNombre, int noches, double total) {
        this.estanciaId = estanciaId;
        this.huespedNombre = huespedNombre;
        this.noches = noches;
        this.total = total;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEstanciaId() { return estanciaId; }
    public void setEstanciaId(int estanciaId) { this.estanciaId = estanciaId; }

    public String getNombreEstancia() { return nombreEstancia; }
    public void setNombreEstancia(String nombreEstancia) { this.nombreEstancia = nombreEstancia; }

    public String getHuespedNombre() { return huespedNombre; }
    public void setHuespedNombre(String huespedNombre) { this.huespedNombre = huespedNombre; }

    public int getNoches() { return noches; }
    public void setNoches(int noches) { this.noches = noches; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
