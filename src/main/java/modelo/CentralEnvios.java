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
        return "registrarPaquete: sin implementar";
    }

    // RF3. Enviar vehiculo a taller - boton "Enviar a taller"
    public String enviarATaller(String placa) {
        return "enviarATaller: sin implementar";
    }
}