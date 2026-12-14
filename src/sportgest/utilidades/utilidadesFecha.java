/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest.utilidades;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.LocalDate;

/**
 *
 * @author Angel
 */
public class utilidadesFecha {
    public static boolean fechaPosterior(LocalDate fecha) {
        return fecha.isAfter(LocalDate.now());
    }
    public static long calcularDiasFecha(LocalDate fecha) {
        return ChronoUnit.DAYS.between(fecha, LocalDate.now());
    }
    public static String getFechaFormato(LocalDate fecha){
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formato);
    }
}
