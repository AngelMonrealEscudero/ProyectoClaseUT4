/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest;

/**
 *
 * @author usumaniana
 */
public class instalacion {
    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;

    public void mostrarInformacion(){
        System.out.println("nombre: " + nombre);
        System.out.println("tipo: " + tipo);
        System.out.println("Precio por hora: " + precioHora);
        System.out.println("Disponibilidad: " + disponible);
    }
    public double calcularPrecio(int horas) {
        return precioHora * horas;
    }
    private static final double IVA = 0.21;
    
    private static int numeroInstalaciones = 0;
    public instalacion(){
        numeroInstalaciones++;
    }
    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

    public String getNombre() {
        return nombre;
    }
    public String getTipo(){
        return tipo;
    }
    public double getPrecioHora(){
        return precioHora;
    }
    public boolean getDisponible(){
        return disponible;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecio(double nuevoPrecio){
        if (nuevoPrecio <= 0) {
            System.out.println("No se puede aplicar el nuevo precio");
        } else {
            precioHora = nuevoPrecio;
        }
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public void setDisponible(boolean disponible){
        this.disponible = disponible;
    }

    public instalacion(String nombre, String tipo, double precioHora) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.disponible = true;
        numeroInstalaciones++;
    }

    public instalacion(String nombre, String tipo, double precioHora, boolean disponible) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.disponible = disponible;
        numeroInstalaciones++;
    }
    public instalacion(instalacion otra) {
        this.nombre = otra.nombre;
        this.tipo = otra.tipo;
        this.precioHora = otra.precioHora;
        this.disponible = otra.disponible;
        numeroInstalaciones++;
    }
    
    
}