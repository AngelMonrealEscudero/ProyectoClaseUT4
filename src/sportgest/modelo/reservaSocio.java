/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author Angel
 */
public class reservaSocio extends reserva {
    private int numeroSocio;

    public reservaSocio(int numeroSocio, String codigo, String nombreCliente, Instalacion Instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        // con el super usaremos el constructor de reserva de la clase reserva y crearemos una reserva de socio.
        super(codigo, nombreCliente, Instalacion, fecha, horaInicio, duracion);
        this.numeroSocio = numeroSocio;
    }
    
    
}
