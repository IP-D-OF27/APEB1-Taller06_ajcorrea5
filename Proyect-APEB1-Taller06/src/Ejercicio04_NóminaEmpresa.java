import java.util.Scanner;
/**
 * Ejercicio 04: Realizar un programa Java que permita pedir por teclado el 
 * nombre de 5 empleados. Por cada empleado se debe solicitar el nombre, numero 
 * de días trabajados y costo del día trabajo. Calcular el valor a cancelar por 
 * la empresa para cada empleado. Presentar un reporte como el siguiente:

NOMBRE	NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10                          $2.5            $25
Nombre 2	11                          $2              $22
Nombre 3	9                           $3              $27
Nombre 4	5                           $4              $20
Nombre 5	12                          $2              $24
 * @author Andy Correa
 * @version 1.0
 */
public class Ejercicio04_NóminaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int empl = 5, dias;
        double precio, total;
        String nombre;
        for (int i = 1; i <= empl; i++) {
            System.out.println("Empleado #" + i);
            System.out.print("Empleado: ");
            nombre = tcl.next();
            System.out.print("Dias trabajados: ");
            dias = tcl.nextInt();
            System.out.print("Costo por dias trabajados: ");
            precio = tcl.nextDouble();
            total = dias * precio;
            System.out.println("Total a pagar:$ "+ total);
        }
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Empleado #1
Empleado: Andy
Dias trabajados: 20
Costo por dias trabajados: 15
Total a pagar:$ 300.0
Empleado #2
Empleado: Diego
Dias trabajados: 15
Costo por dias trabajados: 10
Total a pagar:$ 150.0
Empleado #3
Empleado: Juan
Dias trabajados: 31
Costo por dias trabajados: 20
Total a pagar:$ 620.0
Empleado #4
Empleado: Carlos
Dias trabajados: 30
Costo por dias trabajados: 15
Total a pagar:$ 450.0
Empleado #5
Empleado: Alexis
Dias trabajados: 14
Costo por dias trabajados: 15
Total a pagar:$ 210.0
BUILD SUCCESSFUL (total time: 1 minute 25 seconds)
 */