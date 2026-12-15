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
    // Con este metodo nos va a devolver el nombre del cliente en mayusculas
    public String getNombreClienteMayusculas(){
        return nombreCliente.toUpperCase();
    }
    // Con este metodo haremos un StringBuilder al cual le añadiremos la informacion de la 
    // reserva y luego nos devolvera un string con el stringBuilder completo.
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
    // Con este metodo nos devolvera la fecha en vez de formato dd-mm-yyyy que es el puesto de normal
    // nos la devolvera con el formato que le pongamos nosotros.
    public String getFechaFormato(){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formato);
    }
    // Con este metodo nos devolvera la hora con el formato que nosotros le pongamos
    public String getHoraFormato(){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("hh:mm");
        return horaInicio.format(formato);
    }
    // Con este metodo calcularemos a que hora va a terminar la reserva.
    // Para ello usaremos un metodo de tipo Local Time y le añadiremos el plusHours
    // para que a la hora de inicio que es un Local Time le añada la duracion que tenga la reserva
    // Ejemplo, HoraInicio-4:30 PlusHours(2) HoraFin-6:30
    public LocalTime calcularHoraFin(){
        return horaInicio.plusHours(duracion);
    }
    // Con este metodo nos dira si la fecha que hemos introducido es antes o despues que la fecha de la reserva.
    public boolean comprobarFecha(LocalDate fechaIntroducida){
        return fechaIntroducida.isAfter(fecha);
    }
    // con esto nos devolvera un long que calculara los dias entre la reserva y el dia que le hemos puesto
    public long calcularDiasReserva(LocalDate fechaIntroducida){
        return ChronoUnit.DAYS.between(fechaIntroducida, fecha);
    }
    // Con este metodo nos calculara la duracion que esta en horas en minutos.
    public int getDuracionMinutos(){
        return duracion * 60;
    }
    // Con este metodo tipo localDateTime, nos juntara el LocalDate y el LocalTime que es el de la 
    // hora de inicio y el de la fecha de la reserva
    public LocalDateTime getFechaHoraInicio(){
        return LocalDateTime.of(fecha, horaInicio);
    }
    // Con este metodo nos dira si la fecha es hoy, mañana o otro dia.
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

