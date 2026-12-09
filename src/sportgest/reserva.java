/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest;
import java.time.LocalDate;
import java.time.LocalTime;
/**
 *
 * @author usumaniana
 */
public class reserva {
    // Datos de la reserva
    private String codigo;
    private String nombreCliente;
    private instalacion Instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;
    
    // Creamos una reserva con todos sus datos
    public reserva(String codigo, String nombreCliente, instalacion Instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.Instalacion = Instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }
    // Calculamos el precio de la reserva
    public double calcularPrecio() {
        return Instalacion.calcularPrecio(duracion);
    }
    // Mostramos la informacion que tiene nuestra reserva
    public void mostrarInformacion(){
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre del cliente: " + nombreCliente);
        System.out.println("Instalacion: " + Instalacion.getNombre());
        System.out.println("fecha: " + fecha);
        System.out.println("Hora de inicio: " + horaInicio);
        System.out.println("Hora de fin: " + getHoraFin());
        System.out.println("Duracion de la reserva: " + duracion);
        System.out.println("Precio: " + calcularPrecio() + " euros");
    }
    
    // Calculamos a que hora va a acabar la reserva
    public LocalTime getHoraFin(){
        return horaInicio.plusHours(duracion);
    }
    
    // Creamos reserva pero sin hora de inicio
    public reserva(String codigo, String nombreCliente, instalacion Instalacion, LocalDate fecha, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.Instalacion = Instalacion;
        this.fecha = fecha;
        this.horaInicio = LocalTime.of(9, 0);
        this.duracion = duracion;
    }
    
    
    
}
