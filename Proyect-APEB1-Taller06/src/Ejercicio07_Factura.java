import java.util.Scanner;
/**
 * Ejercicio 07: Una empresa de comercialización de computadoras realiza el 
 * proceso de venta haciendo un descuento por tipo de cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los 
siguiente datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente reporte:
Cliente tipo 1, compra computadora con precio $100
 * @author Andy Correa
 * @version 1.0
 */
public class Ejercicio07_Factura {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, resultado = "";
        int tipoC;
        double costo, descuento, totalPagar;
        for (int i = 1; i <= 7; i++) {
            System.out.println("--Venta"+i+"--");
            System.out.print("Ingrese el nombre del cliente: ");
            nombre = tcl.next();
            System.out.print("Ingrese el costo de la computadora: $");
            costo = tcl.nextDouble();
            System.out.print("Ingrese el tipo de cliente (1,2 u otro): ");
            tipoC = tcl.nextInt();
            if (tipoC == 1)
                descuento = costo * 0.10;
            else if (tipoC == 2)
                descuento = costo * 0.20;
            else
                descuento = 0;
            totalPagar = costo - descuento;
            resultado += "Cliente tipo " + tipoC + ", compra computadora con precio $" + totalPagar + "\n";
        }
        System.out.println("\nREPORTE DE VENTAS:");
        System.out.println(resultado);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
 --Venta1--
Ingrese el nombre del cliente: Andy
Ingrese el costo de la computadora: $1500
Ingrese el tipo de cliente (1,2 u otro): 2
--Venta2--
Ingrese el nombre del cliente: Juan
Ingrese el costo de la computadora: $500
Ingrese el tipo de cliente (1,2 u otro): 1
--Venta3--
Ingrese el nombre del cliente: Alexis
Ingrese el costo de la computadora: $100
Ingrese el tipo de cliente (1,2 u otro): 3
--Venta4--
Ingrese el nombre del cliente: Carlos
Ingrese el costo de la computadora: $750
Ingrese el tipo de cliente (1,2 u otro): 2
--Venta5--
Ingrese el nombre del cliente: Esteban
Ingrese el costo de la computadora: $675
Ingrese el tipo de cliente (1,2 u otro): 1
--Venta6--
Ingrese el nombre del cliente: Jairo
Ingrese el costo de la computadora: $300
Ingrese el tipo de cliente (1,2 u otro): 3
--Venta7--
Ingrese el nombre del cliente: Pablo
Ingrese el costo de la computadora: $900
Ingrese el tipo de cliente (1,2 u otro): 2

REPORTE DE VENTAS:
Cliente tipo 2, compra computadora con precio $1200.0
Cliente tipo 1, compra computadora con precio $450.0
Cliente tipo 3, compra computadora con precio $100.0
Cliente tipo 2, compra computadora con precio $600.0
Cliente tipo 1, compra computadora con precio $607.5
Cliente tipo 3, compra computadora con precio $300.0
Cliente tipo 2, compra computadora con precio $720.0

BUILD SUCCESSFUL (total time: 1 minute 36 seconds)
 */