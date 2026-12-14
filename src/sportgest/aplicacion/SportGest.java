/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sportgest.aplicacion;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import sportgest.modelo.Instalacion;
import sportgest.modelo.reserva;
import sportgest.modelo.reservaSocio;
import sportgest.utilidades.informeReservas;
import sportgest.utilidades.utilidadesFecha;
/**
 *
 * @author usumaniana
 */
public class SportGest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Instalacion pista1 = new Instalacion();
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
        Instalacion pista2 = new Instalacion();
        pista2.setNombre("Pista 2");
        pista2.setTipo("Padel");
        pista2.setPrecio(14);
        pista2.setDisponible(true);
        pista2.mostrarInformacion();
        System.out.println(pista2.calcularPrecio(2) + " euros \n");
        
        
        System.out.println("== PISTA 3 ==");
        Instalacion pista3 = new Instalacion(pista1);
        pista3.mostrarInformacion();
        System.out.println(pista3.calcularPrecio(2) + " euros \n");
        
        System.out.println(Instalacion.getNumeroInstalaciones() + " instalaciones \n");
        
        System.out.println("=== RESERVAS ===");
        System.out.println("== RESERVA 1 ==");
        reserva reserva1 = new reserva(
                "R001",
                "Angel",
                pista1,
                LocalDate.of(2026,12,16),
                LocalTime.of(16, 30),
                3
        );
        reserva1.mostrarInformacion();
        
        System.out.println("\n== RESERVA 2 ==");
        reserva reserva2 = new reserva(
                "R002",
                "Marcos",
                pista2,
                LocalDate.of(2026,12,13),
                LocalTime.of(11, 0),
                2
        );
        reserva2.mostrarInformacion();
        
        System.out.println(reserva1.buscarCliente("Angel"));
        System.out.println(reserva2.buscarCliente("federico"));
        
        System.out.println(reserva1.getNombreClienteMayusculas());
        System.out.println(reserva2.getNombreClienteMayusculas());
        
        System.out.println("== DESCRIPCION ==");
        System.out.println("= RESERVA 1 =");
        System.out.println(reserva1.generarDescipcion());
        System.out.println("= RESERVA 2 =");
        System.out.println(reserva2.generarDescipcion());
        
        System.out.println(reserva1.getFechaFormato());
        System.out.println(reserva1.getHoraFormato());
        
        if (!reserva1.comprobarFecha(LocalDate.of(2026, 12, 16))) {
            System.out.println("La fecha no ha pasado");
        } else {
            System.out.println("La fecha si ha pasado");
        }
        System.out.println(reserva1.calcularDiasReserva(LocalDate.of(2026, 12, 13)) + " dias que quedan");
        
        System.out.println(reserva1.getDuracionMinutos() + " minutos dura la reserva");
        
        System.out.println("== RESERVA SOCIO ==");
        
        reservaSocio reservaSocio1 = new reservaSocio(
                1,
                "R002",
                "Marcos",
                pista2,
                LocalDate.of(2026,12,13),
                LocalTime.of(11, 0),
                2
        );
        
        System.out.println(reservaSocio1.generarDescipcion());
        
        System.out.println("=== COMPROBAR CLASE UTILIDADES FECHA ===");
        if (!utilidadesFecha.fechaPosterior(LocalDate.of(2026, 12, 13))) {
            System.out.println("La fecha no ha pasado");
        } else {
            System.out.println("La fecha si ha pasado ");
        }
        System.out.println(utilidadesFecha.calcularDiasFecha(LocalDate.of(2026, 12, 12)) + " dias hasta " + LocalDate.now());
        
        System.out.println("== Fecha con formato ==");
        System.out.println(utilidadesFecha.getFechaFormato(LocalDate.of(2026, 12, 14)));
        
        System.out.println("=== INFORMES ===");
        System.out.println(informeReservas.generarInforme(reserva1,reserva2));
        
    }
    
}
