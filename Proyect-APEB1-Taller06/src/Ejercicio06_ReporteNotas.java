import java.util.Scanner;
/**
 * Ejercicio 06: Generar un programa Java que permita ingresar 4 estudiantes; 
 * por cada uno de ellos ingresar el nombre del estudiante, el promedio de ciclo. 
 * Presentar el siguiente reporte
NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1               10           Aprobado
Estudiante 2               6.9          Reprobado
Estudiante 3               7            Aprobado
Estudiante 4               5            Reprobado
Atención: con base al valor del promedio, usted debe asignar en cada registro 
* el ESTADO de: Aprobado o Reprobado. (Nota: se reprueba cuando la nota es menor 
* a 7 pts.)
 * @author Andy Correa
 * @version 1.0
 */
public class Ejercicio06_ReporteNotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, estado, resultado;
        resultado = "NOMBRE DEL ESTUDIANTE\t" + "PROMEDIO\t" + "ESTADO" + "\n";
        double prom;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Ingrese el nombre del estudiante: ");
            nombre = tcl.next();
            System.out.print("Ingrese el promedio del estudiante: ");
            prom = tcl.nextDouble();
            if (prom < 7)
                estado = "Reprobado";
            else
                estado = "Aprobado";
            resultado += nombre + "\t\t\t" + prom + "\t\t" + estado + "\n";
        }
        System.out.print(resultado);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese el nombre del estudiante: Andy
Ingrese el promedio del estudiante: 10
Ingrese el nombre del estudiante: Carlos
Ingrese el promedio del estudiante: 6,9
Ingrese el nombre del estudiante: Juan
Ingrese el promedio del estudiante: 7
Ingrese el nombre del estudiante: Alex
Ingrese el promedio del estudiante: 5
NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Andy			10.0		Aprobado
Carlos			6.9		Reprobado
Juan			7.0		Aprobado
Alex			5.0		Reprobado
BUILD SUCCESSFUL (total time: 19 seconds)
 */