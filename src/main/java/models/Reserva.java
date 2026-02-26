package models;

public class Reserva {
    
    // Todo privado
    private String nombreCliente;
    private Habitacion habitacion;
    private int noches;

    public Reserva(String nombreCliente, Habitacion habitacion, int noches) {
        this.nombreCliente = nombreCliente;
        this.habitacion = habitacion;
        this.noches = noches;
        this.habitacion.setDisponible(false); 
    }

    // ================= GETTERS Y SETTERS =================
    
    public String getNombreCliente() { 
        return nombreCliente; 
    }
    
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Habitacion getHabitacion() { 
        return habitacion; 
    }
    
    public void setHabitacion(Habitacion habitacion) {
        // Si le cambian la habitación, liberamos la vieja y ocupamos la nueva
        this.habitacion.setDisponible(true);
        this.habitacion = habitacion;
        this.habitacion.setDisponible(false);
    }

    public int getNoches() { 
        return noches; 
    }
    
    public void setNoches(int noches) {
        this.noches = noches;
    }

    // Lógica del negocio
    public double calcularTotal() {
        return habitacion.getPrecioPorNoche() * noches;
    }
}