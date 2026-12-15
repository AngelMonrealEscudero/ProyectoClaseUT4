/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest.modelo;

/**
 *
 * @author usumaniana
 */
public class Instalacion {
    // Datos de la instalacion
    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;
    
    // Mostramos los datos de la instalacion
    public void mostrarInformacion(){
        System.out.println("nombre: " + nombre);
        System.out.println("tipo: " + tipo);
        System.out.println("Precio por hora: " + precioHora);
        System.out.println("Disponibilidad: " + disponible);
    }
    // Devolvemos el precio calculado
    public double calcularPrecio(int horas) {
        return precioHora * horas;
    }
    public boolean cambiarDisponibilidad(boolean disponible){
        return this.disponible = disponible;
    }
    // Una variable double para tener el IVA
    private static final double IVA = 0.21;
    // Una variable int para saber el numero de instalaciones que tenemos
    private static int numeroInstalaciones = 0;
    /* Un contructor para que cada vez que se cree una nueva instalacion
       se sume uno a la variable de numeroInstalaciones
    */
    public Instalacion(){
        numeroInstalaciones++;
    }
    /* Un metodo Getter que nos devuelve el numero de instlaciones que tenemos*/
    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }
    /* Un metodo Getter para que nos devuelva el nombre de alguna instalacion */
    public String getNombre() {
        return nombre;
    }
    /* Un metodo Getter para que nos devuelva el tipo de alguna instalacion */
    public String getTipo(){
        return tipo;
    }
    /* Un metodo Getter para que nos devuelva el precio de alguna instalacion */
    public double getPrecioHora(){
        return precioHora;
    }
    /* Un metodo Getter para que nos devuelva la disponibilidad de alguna instalacion */
    public boolean getDisponible(){
        return disponible;
    }
    /* Un metodo Setter para poner o cambiarle el nombre a alguna instalacion */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    /* Un metodo Setter para poner o cambiarle el precio a alguna instalacion 
       Con un if que no nos deje poner negativo
    */
    public void setPrecio(double nuevoPrecio){
        if (nuevoPrecio <= 0) {
            System.out.println("No se puede aplicar el nuevo precio");
        } else {
            this.precioHora = nuevoPrecio;
        }
    }
    /* 
       Un metodo Setter para poner el tipo de la instalacion
    */
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    /* 
       Un metodo Setter para poner la disponibilidad de la instalacion
    */
    public void setDisponible(boolean disponible){
        this.disponible = disponible;
    }
    /* 
        Un constructor para poder crear una instalacion metiendole los datos
        Los otros constructores son iguales solo que con mas o menos datos
        O datos de otra instalacion ya creada
    */
    public Instalacion(String nombre, String tipo, double precioHora) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.disponible = true;
        numeroInstalaciones++;
    }

    public Instalacion(String nombre, String tipo, double precioHora, boolean disponible) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        this.disponible = disponible;
        numeroInstalaciones++;
    }
    public Instalacion(Instalacion otra) {
        this.nombre = otra.nombre;
        this.tipo = otra.tipo;
        this.precioHora = otra.precioHora;
        this.disponible = otra.disponible;
        numeroInstalaciones++;
    }
    
    
}