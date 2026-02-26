
package models;

public class Habitacion {
    private String numero;
    private String tipo; // "Sencilla", "Doble", "Suite", etc.
    private double precioPorNoche;
    private boolean disponible;

    public Habitacion(String numero, String tipo, double precioPorNoche) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioPorNoche = precioPorNoche;
        this.disponible = true; // Cuando se crea, por defecto está libre
    }

    // --- Getters y Setters ---
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getPrecioPorNoche() { return precioPorNoche; }
    public void setPrecioPorNoche(double precioPorNoche) { this.precioPorNoche = precioPorNoche; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    
    // Un método breve para mostrar la info junta
    @Override
    public String toString() {
        return "Habitación " + numero + " (" + tipo + ") - $" + precioPorNoche;
    }
}
