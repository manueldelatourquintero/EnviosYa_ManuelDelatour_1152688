package modelo;

import java.util.ArrayList;

/**
- Clase contenedora del sistema: implemente aqui la logica.
- Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
- NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class CentralEnvios {

    private ArrayList<Vehiculo> vehiculos;
    private ArrayList<Paquete> pendientes;

    public CentralEnvios() {
        this.vehiculos = new ArrayList<>();
        this.pendientes = new ArrayList<>();
    }

    private Vehiculo buscarVehiculo(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    private boolean existeGuia(String guia) {
        for (Vehiculo v : vehiculos) {
            for (Paquete p : v.getPaquetes()) {
                if (p.getGuia().equalsIgnoreCase(guia)) {
                    return true;
                }
            }
        }
        for (Paquete p : pendientes) {
            if (p.getGuia().equalsIgnoreCase(guia)) {
                return true;
            }
        }
        return false;
    }

    private Vehiculo buscarMejorVehiculo(double peso) {
        Vehiculo mejorVehiculo = null;
        double mayorCapacidadLibre = -1;

        for (Vehiculo v : vehiculos) {
            if (v.estaDisponible()) {
                double libre = v.getCapacidadLibre();
                if (libre >= peso && libre > mayorCapacidadLibre) {
                    mayorCapacidadLibre = libre;
                    mejorVehiculo = v;
                }
            }
        }
        return mejorVehiculo;
    }

    // RF1. Vehiculos - boton "Registrar vehiculo"
    public String registrarVehiculo(String placa, double capacidad) {
        if (placa == null || placa.trim().isEmpty()) {
            return "Error: la placa es obligatoria";
        }
        if (capacidad < 100 || capacidad > 2000) {
            return "Error: capacidad entre 100 y 2000";
        }

        String placaLimpia = placa.trim();
        if (buscarVehiculo(placaLimpia) != null) {
            return "Error: placa repetida";
        }

        Vehiculo nuevo = new Vehiculo(placaLimpia, capacidad);
        vehiculos.add(nuevo);
        return "Registrado";
    }

    // RF1. Vehiculos - boton "Ver estado"
    public String verEstado() {
        if (vehiculos.isEmpty() && pendientes.isEmpty()) {
            return "No hay vehiculos ni paquetes";
        }

        String hoja = "";

        for (Vehiculo v : vehiculos) {
            hoja += v.getPlaca() + " [" + v.getEstado() + "] "
                  + v.getPesoCargado() + "/" + v.getCapacidad() + " kg";

            hoja += " | Paquetes: ";
            if (v.getPaquetes().isEmpty()) {
                hoja += "ninguno";
            } else {
                int cont = 0;
                for (Paquete p : v.getPaquetes()) {
                    hoja += p.getGuia();
                    cont++;
                    if (cont < v.getPaquetes().size()) {
                        hoja += ", ";
                    }
                }
            }
            hoja += "\n";
        }

        hoja += "Pendientes: ";
        if (pendientes.isEmpty()) {
            hoja += "ninguno";
        } else {
            int contPendientes = 0;
            for (Paquete p : pendientes) {
                hoja += p.getGuia();
                contPendientes++;
                if (contPendientes < pendientes.size()) {
                    hoja += ", ";
                }
            }
        }

        return hoja;
    }

    // RF2. Registrar paquete - boton "Registrar paquete"
    public String registrarPaquete(String guia, String destino, double peso) {
        if (guia == null || guia.trim().isEmpty() || destino == null || destino.trim().isEmpty()) {
            return "Error: guia y destino son obligatorios";
        }
        if (peso <= 0) {
            return "Error: peso mayor que cero";
        }

        String guiaLimpia = guia.trim();
        String destinoLimpio = destino.trim();

        if (existeGuia(guiaLimpia)) {
            return "Error: guia repetida";
        }

        Paquete nuevoPaquete = new Paquete(guiaLimpia, destinoLimpio, peso);
        Vehiculo mejorVehiculo = buscarMejorVehiculo(peso);

        if (mejorVehiculo != null) {
            mejorVehiculo.agregarPaquete(nuevoPaquete);
            return "A " + mejorVehiculo.getPlaca() + " (quedan " + mejorVehiculo.getCapacidadLibre() + " kg)";
        } else {
            pendientes.add(nuevoPaquete);
            return "Pendiente: no cabe en ninguno";
        }
    }

    // RF3. Enviar vehiculo a taller - boton "Enviar a taller"
    public String enviarATaller(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            return "Error: la placa es obligatoria";
        }

        String placaLimpia = placa.trim();
        Vehiculo vehiculo = buscarVehiculo(placaLimpia);
        if (vehiculo == null) {
            return "Error: no existe";
        }
        if (!vehiculo.estaDisponible()) {
            return "Error: ya esta en taller";
        }

        ArrayList<Paquete> paquetesAEnviar = new ArrayList<>();
        for (Paquete p : vehiculo.getPaquetes()) {
            paquetesAEnviar.add(p);
        }

        vehiculo.setEstado("EN TALLER");
        vehiculo.vaciarPaquetes();

        int redistribuidos = 0;
        int quedaronPendientes = 0;
        String detalle = "";

        for (Paquete p : paquetesAEnviar) {
            Vehiculo destinoVehiculo = buscarMejorVehiculo(p.getPeso());
            if (destinoVehiculo != null) {
                destinoVehiculo.agregarPaquete(p);
                redistribuidos++;
                detalle += p.getGuia() + " pasa a " + destinoVehiculo.getPlaca() + "; ";
            } else {
                pendientes.add(p);
                quedaronPendientes++;
                detalle += p.getGuia() + " queda pendiente; ";
            }
        }

        String resumen = redistribuidos + " redistribuidos, " + quedaronPendientes + " pendientes";
        if (detalle.isEmpty()) {
            return vehiculo.getPlaca() + " enviado a taller (estaba vacio). " + resumen;
        }
        return detalle + resumen;
    }
}