import java.util.Scanner;

/**
Ejercicio 04: "Nómina empresa: Realizar un programa Java que permita pedir por
* teclado el nombre de 5 empleados. Por cada empleado se debe solicitar el
* nombre, numero de días trabajados y costo del día trabajo. Calcular el valor
* a cancelar por la empresa para cada empleado. Presentar un reporte como el 
* siguiente:
* NOMBRE	NUMERO DE DÍAS TRABAJADOS    COSTO DEL DÍA   CANTIDAD A CANCELAR
Nombre 1	10                              $2.5                 $25
Nombre 2	11                              $2                   $22
Nombre 3	9                               $3                   $27
Nombre 4	5                               $4                   $20
Nombre 5	12                              $2                   $24"
 * @author Joaquín Sánchez
 * @version 1.0
 */

public class Ejercicio04_Nomina_empresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String resultado = "";
        int dias;
        double costodia, cancelar;
        String nombre;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Ingrese el nombre: ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese el numero de dias trabajados: ");
            dias = tcl.nextInt();
            System.out.print("Ingrese el costo por día: ");
            costodia = tcl.nextDouble();
            tcl.nextLine();
            cancelar = costodia * dias;
            resultado += String.format("Dias trabajados: %d Costo del dia: %.2f "
                    + "Total a cancelar: %.2f\n", dias, costodia, cancelar);
        }
        System.out.println(resultado);       
    }
}

/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el nombre: Juan
Ingrese el numero de dias trabajados: 10
Ingrese el costo por d�a: 2,5
Ingrese el nombre: Pablo
Ingrese el numero de dias trabajados: 11
Ingrese el costo por d�a: 2
Ingrese el nombre: Pepe
Ingrese el numero de dias trabajados: 9
Ingrese el costo por d�a: 3
Ingrese el nombre: Paula
Ingrese el numero de dias trabajados: 5
Ingrese el costo por d�a: 4
Ingrese el nombre: Joaquin
Ingrese el numero de dias trabajados: 12
Ingrese el costo por d�a: 2
Dias trabajados: 10 Costo del dia: 2,50 Total a cancelar: 25,00
Dias trabajados: 11 Costo del dia: 2,00 Total a cancelar: 22,00
Dias trabajados: 9 Costo del dia: 3,00 Total a cancelar: 27,00
Dias trabajados: 5 Costo del dia: 4,00 Total a cancelar: 20,00
Dias trabajados: 12 Costo del dia: 2,00 Total a cancelar: 24,00

BUILD SUCCESSFUL (total time: 34 seconds)
 */