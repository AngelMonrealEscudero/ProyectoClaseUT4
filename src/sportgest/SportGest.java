/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sportgest;
import sportgest.instalacion;
import sportgest.reserva;
/**
 *
 * @author usumaniana
 */
public class SportGest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        instalacion pista1 = new instalacion();
        pista1.setNombre("Pista 1");
        pista1.setTipo("Padel");
        pista1.setPrecio(12);
        pista1.setDisponible(true);
        
        pista1.mostrarInformacion();
        pista1.setDisponible(false);
        System.out.println(pista1.calcularPrecio(2) + " euros");
        
        pista1.setPrecio(15);
        
        instalacion pista2 = new instalacion();
        pista2.setNombre("Pista 2");
        pista2.setTipo("Padel");
        pista2.setPrecio(14);
        pista2.setDisponible(true);
        
        pista2.mostrarInformacion();
        
        System.out.println(instalacion.getNumeroInstalaciones() + " instalaciones");
        
        instalacion pista3 = new instalacion(pista1);
        
        pista3.mostrarInformacion();
    }
    
}
