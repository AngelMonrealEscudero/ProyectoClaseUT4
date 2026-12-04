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
    public String nombre;
    public String tipo;
    public double precioHora;
    public boolean disponible;

    public void mostrarInformacion(){
        System.out.println("nombre: " + nombre);
        System.out.println("tipo: " + tipo);
        System.out.println("Precio por hora: " + precioHora);
        System.out.println("Disponibilidad: " + disponible);
    }
    public double calcularPrecio(int horas) {
        return precioHora * horas;
    }
    public boolean cambiarDisponibilidad(boolean disponible){
        return !disponible;
    }
    public void cambiarDisponibilidad(){
        this.disponible = disponible;
    }
    public static final double IVA = 0.21;
    
    public static int numeroInstalaciones = 0;
    public instalacion(){
        numeroInstalaciones++;
    }
    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }
    
}