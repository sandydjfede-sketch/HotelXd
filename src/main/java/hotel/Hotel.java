package hotel;

import controllers.HotelControlador;
import models.HotelModelo;
import views.HotelV;

public class Hotel {
    public static void main(String[] args) {
        // 1. Instanciamos la vista y el modelo
        HotelV vista = new HotelV();
        HotelModelo modelo = new HotelModelo();
        
        // 2. Le pasamos esa vuelta al controlador
        HotelControlador controlador = new HotelControlador(vista, modelo);
        
        // 3. ¡Arrancamos!
        controlador.iniciar();
    }
}