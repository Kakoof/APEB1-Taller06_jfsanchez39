import java.util.Scanner;

/**
Ejercicio 06: "Reporte de notas: Generar un programa Java que permita ingresar 
* 4 estudiantes; por cada uno de ellos ingresar el nombre del estudiante, el 
* promedio de ciclo. Presentar el siguiente reporte

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1	10	Aprobado
Estudiante 2	6.9	Reprobado
Estudiante 3	7	Aprobado
Estudiante 4	5	Reprobado
Atención: con base al valor del promedio, usted debe asignar en cada 
* registro el ESTADO de: Aprobado o Reprobado. (Nota: se reprueba cuando
* la nota es menor a 7 pts.)"
 * @author Joaquín Sánchez
 * @version 1.0
 */

public class Ejercicio06_Reporte_de_notas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String rta = "";
        String nombre, estado;
        double nota;
        for (int i = 1; i < 5; i++) {
            System.out.println("Ingrese el nombre del estudiante: ");
            nombre = tcl.nextLine();
            System.out.println("Ingrese la nota del estudiante: ");
            nota = tcl.nextDouble();
            if (nota >= 7) 
                estado = "aprobado";
            else
                estado = "reprobado";
            rta += String.format("Nombre: %s Nota: %.2f Estado: %s\n", nombre, nota,
                    estado);
            tcl.nextLine();
        }
        System.out.println(rta);
    }
}

/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el nombre del estudiante: 
Joaquin
Ingrese la nota del estudiante: 
10
Ingrese el nombre del estudiante: 
Paula
Ingrese la nota del estudiante: 
6,9
Ingrese el nombre del estudiante: 
Paul
Ingrese la nota del estudiante: 
7
Ingrese el nombre del estudiante: 
Gabriel
Ingrese la nota del estudiante: 
5
Nombre: Joaquin Nota: 10,00 Estado: aprobado
Nombre: Paula Nota: 6,90 Estado: reprobado
Nombre: Paul Nota: 7,00 Estado: aprobado
Nombre: Gabriel Nota: 5,00 Estado: reprobado

BUILD SUCCESSFUL (total time: 23 seconds)
 */