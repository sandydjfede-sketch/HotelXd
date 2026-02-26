package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import models.Habitacion;
import models.HotelModelo;
import models.Reserva;
import views.HotelV;

public class HotelControlador implements ActionListener {

    private HotelV vista;
    private HotelModelo modelo;

    public HotelControlador(HotelV vista, HotelModelo modelo) {
        this.vista = vista;
        this.modelo = modelo;

        // Poniéndole orejas a los botones de todas las pestañas
        this.vista.btnActualizarHabitaciones.addActionListener(this);
        this.vista.btnIrAReservar.addActionListener(this);
        this.vista.btnConfirmarReserva.addActionListener(this);
        this.vista.btnActualizarReservas.addActionListener(this);
        this.vista.btnCalcularGanancias.addActionListener(this);
        
        // ¡LA NUEVA OREJA DEL FILTRO!
        if (this.vista.cmbFiltroTipo != null) {
            this.vista.cmbFiltroTipo.addActionListener(this);
        }
    }

    public void iniciar() {
        vista.setTitle("Gestión Hotel Paradise - Admin");
        vista.setLocationRelativeTo(null);
        
        // Cargar los datos la primera vez que se abre la ventana
        actualizarTablaHabitaciones();
        actualizarComboReservas();
        actualizarTablaReservas();
        
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        // ================= PESTAÑA 1: HABITACIONES =================
        if (e.getSource() == vista.btnActualizarHabitaciones) {
            actualizarTablaHabitaciones();
            JOptionPane.showMessageDialog(vista, "Lista de habitaciones refrescada, mi pez.");
        }

        // ¡EL EVENTO PARA CUANDO CAMBIA EL FILTRO!
        if (e.getSource() == vista.cmbFiltroTipo) {
            actualizarTablaHabitaciones();
        }

        if (e.getSource() == vista.btnIrAReservar) {
            int fila = vista.tblHabitaciones.getSelectedRow();
            if (fila >= 0) {
                // Pasamos a la pestaña 2 (índice 1)
                vista.jTabbedPane1.setSelectedIndex(1); 
                actualizarComboReservas(); 
            } else {
                JOptionPane.showMessageDialog(vista, "¡Pilas huevón! Seleccione una habitación de la tabla primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }

        // ================= PESTAÑA 2: RESERVAR =================
        if (e.getSource() == vista.btnConfirmarReserva) {
            String nombre = vista.txtNombreCliente.getText();
            int noches = (int) vista.spnNoches.getValue();
            
            if (nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "No sea pendejo, ponga el nombre del cliente.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Object seleccionCombo = vista.cmbHabitacionReserva.getSelectedItem();
            if (seleccionCombo == null) {
                JOptionPane.showMessageDialog(vista, "No hay habitaciones libres para reservar, pailas.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String seleccionStr = seleccionCombo.toString();
            String numeroHabitacion = seleccionStr.split(" - ")[0];

            boolean exito = modelo.hacerReserva(nombre, numeroHabitacion, noches);
            
            if (exito) {
                JOptionPane.showMessageDialog(vista, "¡Coronamos! Reserva confirmada para " + nombre + ".");
                vista.txtNombreCliente.setText("");
                vista.spnNoches.setValue(1);
                
                actualizarTablaHabitaciones();
                actualizarComboReservas();
                actualizarTablaReservas();
            } else {
                JOptionPane.showMessageDialog(vista, "Uy zona, algo falló. De pronto la pieza ya se ocupó.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // ================= PESTAÑA 3: RESERVAS =================
        if (e.getSource() == vista.btnActualizarReservas) {
            actualizarTablaReservas();
            JOptionPane.showMessageDialog(vista, "Reservas actualizadas al pelo.");
        }

        // ================= PESTAÑA 4: GANANCIAS =================
        if (e.getSource() == vista.btnCalcularGanancias) {
            double total = modelo.calcularBeneficiosTotales();
            vista.lblTotalGanancias.setText("$ " + total);
        }
    }

    // ================= MÉTODOS DE APOYO PARA LLENAR LA INTERFAZ =================

    // ¡MÉTODO ACTUALIZADO CON LA LÓGICA DEL FILTRO!
    private void actualizarTablaHabitaciones() {
        if (vista.tblHabitaciones == null) return; // Por si acaso la vista no ha cargado bien
        
        DefaultTableModel tabla = (DefaultTableModel) vista.tblHabitaciones.getModel();
        tabla.setRowCount(0); 
        
        List<Habitacion> habitaciones = modelo.getTodasLasHabitaciones();
        int libres = 0;

        // Sacamos el texto del filtro cuidando que no esté nulo
        String filtro = "Todas";
        if (vista.cmbFiltroTipo != null && vista.cmbFiltroTipo.getSelectedItem() != null) {
            filtro = vista.cmbFiltroTipo.getSelectedItem().toString();
        }

        for (Habitacion h : habitaciones) {
            if (filtro.equals("Todas") || h.getTipo().equals(filtro)) {
                
                Object[] fila = new Object[4];
                fila[0] = h.getNumero();
                fila[1] = h.getTipo();
                fila[2] = h.getPrecioPorNoche();
                fila[3] = h.isDisponible() ? "Libre" : "Ocupada";
                tabla.addRow(fila);
                
                if (h.isDisponible()) libres++;
            }
        }
        
        if (vista.lblTotalDisponibles != null) {
            vista.lblTotalDisponibles.setText("Total disponibles: " + libres);
        }
    }

    private void actualizarComboReservas() {
        if (vista.cmbHabitacionReserva == null) return;
        
        vista.cmbHabitacionReserva.removeAllItems(); 
        List<Habitacion> disponibles = modelo.getHabitacionesDisponibles();
        
        for (Habitacion h : disponibles) {
            vista.cmbHabitacionReserva.addItem(h.getNumero() + " - " + h.getTipo());
        }
    }

    private void actualizarTablaReservas() {
        if (vista.tblReservas == null) return;
        
        DefaultTableModel tabla = (DefaultTableModel) vista.tblReservas.getModel();
        tabla.setRowCount(0); 

        List<Reserva> reservas = modelo.getTodasLasReservas();

        for (Reserva r : reservas) {
            Object[] fila = new Object[4];
            fila[0] = r.getNombreCliente();
            fila[1] = r.getHabitacion().getNumero();
            fila[2] = r.getNoches();
            fila[3] = r.calcularTotal();
            tabla.addRow(fila);
        }
    }
}