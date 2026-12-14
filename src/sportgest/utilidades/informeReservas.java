/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportgest.utilidades;

import sportgest.modelo.reserva;
import sportgest.modelo.Instalacion;
import java.time.LocalDate;
import java.time.LocalTime;
/**
 *
 * @author Angel
 */
public class informeReservas {
    public static String generarInforme(reserva... reservas){
        StringBuilder informe = new StringBuilder();
        
        double importeTotal = 0;
        
        // Preguntar a Antonio (Ayuda chatGPT)
        for (reserva r : reservas) {
            importeTotal+=r.calcularPrecio();
        }
        informe.append("=====================================\n");
        informe.append("\tSPORTGEST - INFORME\n");
        informe.append("=====================================\n\n");
        informe.append("Fecha: " + LocalDate.now() + "\n\n");
        informe.append("Numero de reservas: " + reservas.length + "\n");
        informe.append("Numero de Instalaciones: " + Instalacion.getNumeroInstalaciones() + "\n\n");
        informe.append("RESERVAS\n");
        informe.append("--------------------------\n");
        
        // Preguntar a Antonio (Ayuda ChatGPT)
        for (reserva r : reservas) {
            informe.append(r.generarDescipcion());
            informe.append("\n\n");
        }
        informe.append("--------------------------\n");
        informe.append("IMPORTE TOTAL: " + importeTotal +"\n");
        informe.append("==========================");
        
        
        String informeString = informe.toString();
        return informeString;
    }
}
