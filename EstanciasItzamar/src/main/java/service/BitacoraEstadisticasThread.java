package service;

import java.util.List;
import model.Estancia;

public class BitacoraEstadisticasThread extends Thread {
    private final List<Estancia> estancias;

    public BitacoraEstadisticasThread(List<Estancia> estancias) {
        super("BitacoraEstadisticas-Itzamar");
        this.estancias = estancias;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(150);
            int disponibles = 0;
            double sumaPrecios = 0;
            for (Estancia e : estancias) {
                if (e.isDisponible()) {
                    disponibles++;
                }
                sumaPrecios += e.getPrecioNoche();
            }
            double promedio = estancias.isEmpty() ? 0 : sumaPrecios / estancias.size();
            System.out.println("[Estancias Itzamar | " + getName() + "] Total: "
                    + estancias.size() + ", Disponibles: " + disponibles
                    + ", Precio promedio/noche: $" + String.format("%.2f", promedio));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Hilo de estadísticas interrumpido: " + e.getMessage());
        }
    }
}
