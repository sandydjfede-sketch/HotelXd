package models;

import java.util.ArrayList;
import java.util.List;

public class HotelModelo {
    
    private List<Habitacion> listaHabitaciones;
    private List<Reserva> listaReservas;

    public HotelModelo() {
        this.listaHabitaciones = new ArrayList<>();
        this.listaReservas = new ArrayList<>();
        
        // Vamos a meterle unas habitaciones por defecto para que no arranque en blanco 
        listaHabitaciones.add(new Habitacion("101", "Sencilla", 80000));
        listaHabitaciones.add(new Habitacion("102", "Doble", 120000));
        listaHabitaciones.add(new Habitacion("201", "Suite", 250000));
        listaHabitaciones.add(new Habitacion("202", "Doble", 120000));
        listaHabitaciones.add(new Habitacion("301", "Sencilla", 80000));
        listaHabitaciones.add(new Habitacion("302", "Sencilla", 80000));
        listaHabitaciones.add(new Habitacion("401", "Presidencial", 500000));
    }

    // --- Lógica de Habitaciones ---
    public List<Habitacion> getTodasLasHabitaciones() {
        return listaHabitaciones;
    }

    public List<Habitacion> getHabitacionesDisponibles() {
        List<Habitacion> disponibles = new ArrayList<>();
        for (Habitacion hab : listaHabitaciones) {
            if (hab.isDisponible()) {
                disponibles.add(hab);
            }
        }
        return disponibles;
    }

    // --- Lógica de Reservas ---
    public boolean hacerReserva(String nombreCliente, String numeroHabitacion, int noches) {
        // Buscamos la habitación a ver si existe y está libre
        for (Habitacion hab : listaHabitaciones) {
            if (hab.getNumero().equals(numeroHabitacion) && hab.isDisponible()) {
                Reserva nuevaReserva = new Reserva(nombreCliente, hab, noches);
                listaReservas.add(nuevaReserva);
                return true; // Coronamos la reserva
            }
        }
        return false; // Paila, no existe o está ocupada
    }

    public List<Reserva> getTodasLasReservas() {
        return listaReservas;
    }

    // --- Lógica de Plata ---
    public double calcularBeneficiosTotales() {
        double totalPlata = 0;
        for (Reserva res : listaReservas) {
            totalPlata += res.calcularTotal();
        }
        return totalPlata;
    }
}
