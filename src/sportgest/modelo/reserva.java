/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest.modelo;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author usumaniana
 */
public class reserva {
    // Datos de la reserva
    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;
    
    // Creamos una reserva con todos sus datos
    public reserva(String codigo, String nombreCliente, Instalacion Instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = Instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }
    // Calculamos el precio de la reserva
    public double calcularPrecio() {
        return instalacion.calcularPrecio(duracion);
    }
    // Mostramos la informacion que tiene nuestra reserva
    public void mostrarInformacion(){
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre del cliente: " + nombreCliente);
        System.out.println("Instalacion: " + instalacion.getNombre());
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
    public reserva(String codigo, String nombreCliente, Instalacion Instalacion, LocalDate fecha, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = Instalacion;
        this.fecha = fecha;
        this.horaInicio = LocalTime.of(9, 0);
        this.duracion = duracion;
    }
    // Este metodo comprueba si la cadena de texto que hemos puesto esta en la reserva.
    public boolean buscarCliente(String texto){
        return nombreCliente.contains(texto);
    }
    
    public String getNombreClienteMayusculas(){
        return nombreCliente.toUpperCase();
    }
    public String generarDescipcion(){
        StringBuilder descripcion = new StringBuilder();
        descripcion.append("Reserva: " + codigo);
        descripcion.append("\nCliente: " + nombreCliente);
        descripcion.append("\nReserva: " + instalacion.getNombre() + " (" + instalacion.getTipo() +")");
        descripcion.append("\nFecha: " + fecha);
        descripcion.append("\nFecha: " + horaInicio + " - " + getHoraFin());
        descripcion.append("\nPrecio: " + calcularPrecio());
        
        return descripcion.toString(); 
    }
    public String getFechaFormato(){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formato);
    }
    
    public String getHoraFormato(){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("hh:mm");
        return horaInicio.format(formato);
    }
    public LocalTime calcularHoraFin(){
        return horaInicio.plusHours(duracion);
    }
    public boolean comprobarFecha(LocalDate fechaIntroducida){
        return fechaIntroducida.isAfter(fecha);
    }
    public long calcularDiasReserva(LocalDate fechaIntroducida){
        return ChronoUnit.DAYS.between(fechaIntroducida, fecha);
    }
    
    public int getDuracionMinutos(){
        return duracion * 60;
    }
    
    public LocalDateTime getFechaHoraInicio(){
        return LocalDateTime.of(fecha, horaInicio);
    }
    
    public String comprobarDiaReserva() {
        if (fecha.isEqual(LocalDate.now())) {
            return "La fecha es hoy";
        } else if (fecha.isAfter(LocalDate.now().plusDays(1))) {
            return "La fecha es mañana";
        } else {
            return "La reserva es otro dia";
        }
    }

}

