/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sportgest.aplicacion;

//Estos son los imports con esto podemos usar otras clases de java
import java.time.LocalDate;
import java.time.LocalTime;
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
        // Con esto vamos a hacer una nueva instalacion con un constructor que hay en la clase instalacion
        // Este constructor esta vacio por eos le metemos los metodos setter para añadirle la informacion.
        Instalacion pista1 = new Instalacion();
        pista1.setNombre("Pista 1");
        pista1.setTipo("Padel");
        pista1.setPrecio(12);
        pista1.setDisponible(true);
        
        System.out.println("=== PISTAS ===");
        System.out.println("== PISTA 1 ==");
        // Con este metodo mostramos la informacion que le hemos añadido a la pista 1
        pista1.mostrarInformacion();
        pista1.setDisponible(false);
        // Imprimiremos en pantalla el valor que nos ha devuelto el metodo de calcular precio.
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
        // Esta pista la vamos a crear con la informacion que tiene la pista 1 mediante un constructor que tenemos en la clase
        // Instalacion ese constructor se le introduce una variable que sea instalacion y le pondra los datos de esa instalacion
        // A otra instalacion
        Instalacion pista3 = new Instalacion(pista1);
        pista3.mostrarInformacion();
        System.out.println(pista3.calcularPrecio(2) + " euros \n");
        
        // Esto nos imprimira por pantalla el numero de instalaciones que tenemos, ya que en cada constructor tenemos una
        // variable que se va aumentando cada vez que hacemos una instalacion.
        System.out.println(Instalacion.getNumeroInstalaciones() + " instalaciones \n");
        
        System.out.println("=== RESERVAS ===");
        System.out.println("== RESERVA 1 ==");
        // Con esto crearemos la reserva mediante un constructor en la clase reserva
        // Para crear la reserva el constructor nos pide los datos de la reserva.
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
        
        // Con esto comprobaremos los clientes que tenemos, es decir, podremos mirar si el nombre que 
        // contiene la reserva esta en alguna reserva si esa reserva contiene las letras que hemos puesto
        // pues nos saldra un true y si no las tiene un false.
        System.out.println(reserva1.buscarCliente("Angel"));
        System.out.println(reserva2.buscarCliente("federico"));
        
        // Con esto sacaremos el nombre el cliente de una reserva en mayusculas.
        System.out.println(reserva1.getNombreClienteMayusculas());
        System.out.println(reserva2.getNombreClienteMayusculas());
        
        System.out.println("== DESCRIPCION ==");
        // Con esto imprimiremos una descripcion que hara un metodo de la reserva
        // el metodo hara un StringBuilder metiendole los datos de la reserva y nos devolvera
        // un string que saldra en pantalla.
        System.out.println("= RESERVA 1 =");
        System.out.println(reserva1.generarDescipcion());
        System.out.println("= RESERVA 2 =");
        System.out.println(reserva2.generarDescipcion());
        
        // Con estas dos ordenes imprimiremos por pantalla la fecha y hora con formato que hemos puesto
        // nosotros.
        System.out.println(reserva1.getFechaFormato());
        System.out.println(reserva1.getHoraFormato());
        
        // Este if nos comprueba que si es false a la fecha que le hemos introducido
        // pues nos sacara por pantalla que la fecha no ha pasado, pero si es true
        // nos sacara por pantalla que la fecha si ha pasado
        if (!reserva1.comprobarFecha(LocalDate.of(2026, 12, 16))) {
            System.out.println("La fecha no ha pasado");
        } else {
            System.out.println("La fecha si ha pasado");
        }
        // Esto nos sacara por pantalla los dias que quedan de la fecha que le introduzcamos hasta el dia actual.
        System.out.println(reserva1.calcularDiasReserva(LocalDate.of(2026, 12, 13)) + " dias que quedan");
        // Esto nos sacara por pantalla los minutos de cada reserva.
        System.out.println(reserva1.getDuracionMinutos() + " minutos dura la reserva");
        
        System.out.println("== RESERVA SOCIO ==");
        // con esto haremos una clase de socios que tiene herencia de la clase reserva.
        // usaremos el super para llamar al constructor de la clase reserva y poder crear una reserva
        // y le añadiremos una variable nueva llamada numeroSocio.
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
