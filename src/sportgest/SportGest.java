/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sportgest;
import sportgest.instalacion;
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
        pista1.nombre = "Pista de padel";
        pista1.tipo = "Padel";
        pista1.precioHora = 12;
        pista1.disponible = true;
        
        pista1.mostrarInformacion();
        pista1.cambiarDisponibilidad();
        System.out.println(pista1.calcularPrecio(2) + " euros");
    }
    
}
