package modelo;

import java.util.ArrayList;

public class Vehiculo {

    private String placa;
    private double capacidad;
    private String estado;
    private ArrayList<Paquete> paquetes;

    public Vehiculo(String placa, double capacidad) {
        this.placa = placa;
        this.capacidad = capacidad;
        this.estado = "DISPONIBLE";
        this.paquetes = new ArrayList<>();
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public ArrayList<Paquete> getPaquetes() {
        return paquetes;
    }

    public double getPesoCargado() {
        double total = 0;
        for (Paquete p : paquetes) {
            total += p.getPeso();
        }
        return total;
    }
}