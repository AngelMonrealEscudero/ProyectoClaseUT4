/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sportgest;
import java.time.LocalDate;
import java.time.LocalTime;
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
        
        System.out.println("=== PISTAS ===");
        System.out.println("== PISTA 1 ==");
        pista1.mostrarInformacion();
        pista1.setDisponible(false);
        System.out.println(pista1.calcularPrecio(3) + " euros \n");
        pista1.setPrecio(15);
        
        System.out.println("== PISTA 2 ==");
        instalacion pista2 = new instalacion();
        pista2.setNombre("Pista 2");
        pista2.setTipo("Padel");
        pista2.setPrecio(14);
        pista2.setDisponible(true);
        pista2.mostrarInformacion();
        System.out.println(pista2.calcularPrecio(2) + " euros \n");
        
        
        System.out.println("== PISTA 3 ==");
        instalacion pista3 = new instalacion(pista1);
        pista3.mostrarInformacion();
        System.out.println(pista3.calcularPrecio(2) + " euros \n");
        
        System.out.println(instalacion.getNumeroInstalaciones() + " instalaciones \n");
        
        System.out.println("=== RESERVAS ===");
        System.out.println("== RESERVA 1 ==");
        reserva reserva1 = new reserva(
                "001",
                "Angel",
                pista1,
                LocalDate.of(2026,12,16),
                LocalTime.of(16, 30),
                3
        );
        reserva1.mostrarInformacion();
        
        System.out.println("\n== RESERVA 2 ==");
        reserva reserva2 = new reserva(
                "002",
                "Marcos",
                pista2,
                LocalDate.of(2026,12,13),
                LocalTime.of(11, 0),
                2
        );
        reserva2.mostrarInformacion();
    }
    
}
