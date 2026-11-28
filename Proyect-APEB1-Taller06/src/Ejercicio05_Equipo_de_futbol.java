import java.util.Scanner;

/**
 * Ejercicio 05: "Equipo de futbol: Generar una solución que permita ingresar 
 * jugadores de fútbol; por cada jugador se debe solicitar:

Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida.
* Se debe imprimir el siguiente reporte (usar una cadena de acumulación):

Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87"
 * @author Joaquín Sánchez
 * @version 1.0
 */

public class Ejercicio05_Equipo_de_futbol {
    public static void main(String [] args) {
        Scanner tcl = new Scanner(System.in);  
        String rta = "";
        String nombre;
        int edad, n = 0;
        String rol;
        double estatura, promedad = 0, promest = 0;
        System.out.print("¿Cuantos jugadores quiere ingresar?: ");
        n = tcl.nextInt();
        tcl.nextLine();
        for (int i = 1; i <= n; i++) {
            System.out.print("Ingrese el nombre: ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese el rol del jugador: ");
            rol = tcl.nextLine();
            System.out.print("Ingrese la edad del jugador: ");
            edad = tcl.nextInt();
            System.out.print("Ingrese la estatura del jugador: ");
            estatura = tcl.nextDouble();           
            promedad += edad;
            promest += estatura;
            rta += String.format("Nombre: %s Rol: %s Edad: %d Estatura: %.2f\n "
                    , nombre, rol, edad, estatura);
            tcl.nextLine();
        }
        promedad = promedad / n;
        promest = promest / n;
        System.out.printf("%s\n Promedio edad: %.2f\n Promedio estatura: %.2f",
                rta, promedad, promest);
        
    }
    
}

/***
 * EVIDENCIA DEL RUN:
run:
�Cuantos jugadores quiere ingresar?: 6
Ingrese el nombre: Alexander Dominguez
Ingrese el rol del jugador: Arquero
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,95
Ingrese el nombre: Xavier Arreaga
Ingrese el rol del jugador: Defensa
Ingrese la edad del jugador: 24
Ingrese la estatura del jugador: 1,85
Ingrese el nombre: Moisés Caicedo
Ingrese el rol del jugador: Mediocentro
Ingrese la edad del jugador: 19
Ingrese la estatura del jugador: 1,88
Ingrese el nombre: Ángel Mena
Ingrese el rol del jugador: Delantero
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,75
Ingrese el nombre: Michael Estrada
Ingrese el rol del jugador: Delantero
Ingrese la edad del jugador: 27
Ingrese la estatura del jugador: 1,93
Ingrese el nombre: Lionel Messi
Ingrese el rol del jugador: Delantero
Ingrese la edad del jugador: 39
Ingrese la estatura del jugador: 1,70
Nombre: Alexander Dominguez Rol: Arquero Edad: 32 Estatura: 1,95
 Nombre: Xavier Arreaga Rol: Defensa Edad: 24 Estatura: 1,85
 Nombre: Mois�s Caicedo Rol: Mediocentro Edad: 19 Estatura: 1,88
 Nombre: �ngel Mena Rol: Delantero Edad: 32 Estatura: 1,75
 Nombre: Michael Estrada Rol: Delantero Edad: 27 Estatura: 1,93
 Nombre: Lionel Messi Rol: Delantero Edad: 39 Estatura: 1,70
 
 Promedio edad: 28,83
 Promedio estatura: 1,84BUILD SUCCESSFUL (total time: 1 minute 36 seconds)
 */