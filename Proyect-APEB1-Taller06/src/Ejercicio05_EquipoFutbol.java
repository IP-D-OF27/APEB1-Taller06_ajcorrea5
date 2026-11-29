import java.util.Scanner;
/**
 * Ejercicio 05: Generar una solución que permita ingresar jugadores de fútbol; 
 * por cada jugador se debe solicitar:
Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
Se debe imprimir el siguiente reporte (usar una cadena de acumulación):

Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87
 * @author Andy Correa
 * @version 1.0
 */
public class Ejercicio05_EquipoFutbol {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, posicion, respuesta, listado = "";
        int edad, contEdad = 0, contEsta = 0, i=0;
        double estatura, acumEdad = 0, acumEsta = 0, promEdad, promEsta;
        do{
            i++;
            System.out.print("Ingrese el nombre del jugador: ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese la posicion en la que juega: ");
            posicion = tcl.nextLine();
            System.out.print("Ingrese la edad del jugador: ");
            edad = tcl.nextInt();
            acumEdad+= edad;
            contEdad++;
            System.out.print("Ingrese la estatura del jugador: ");
            estatura = tcl.nextDouble();
            acumEsta+= estatura;
            contEsta++;
            tcl.nextLine();
            System.out.println("¿Desea ingresar otro dato? (si/no)");
            respuesta = tcl.nextLine();
            listado += i+". " + nombre + ", -" + posicion + "-, edad: " + edad + ", "+"estatura: "+estatura + "\n";
        }while(respuesta.equalsIgnoreCase("si"));
        promEdad = acumEdad / contEdad;
        promEsta = acumEsta / contEsta;
        System.out.println("--Listado de Jugadores--");
        System.out.print(listado);
        System.out.printf("Promedio de edades: %.2f%%%n", promEdad);
        System.out.printf("Promedio de Estatura: %.2f%%%n", promEsta);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese el nombre del jugador: Alexander Dominguez
Ingrese la posicion en la que juega: Arquero
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,95
�Desea ingresar otro dato? (si/no)
si
Ingrese el nombre del jugador: Xavier Arreaga
Ingrese la posicion en la que juega: Defensa
Ingrese la edad del jugador: 24
Ingrese la estatura del jugador: 1,85
�Desea ingresar otro dato? (si/no)
si
Ingrese el nombre del jugador: Moisés Caicedo
Ingrese la posicion en la que juega: Mediocentro
Ingrese la edad del jugador: 19
Ingrese la estatura del jugador: 1,88
�Desea ingresar otro dato? (si/no)
si
Ingrese el nombre del jugador: Ángel Mena
Ingrese la posicion en la que juega: Delantero
Ingrese la edad del jugador: 32
Ingrese la estatura del jugador: 1,75
�Desea ingresar otro dato? (si/no)
si
Ingrese el nombre del jugador: Michael Estrada
Ingrese la posicion en la que juega: Delantero
Ingrese la edad del jugador: 27
Ingrese la estatura del jugador: 1,93
�Desea ingresar otro dato? (si/no)
no
--Listado de Jugadores--
1. Alexander Dominguez, -Arquero-, edad: 32, estatura: 1.95
2. Xavier Arreaga, -Defensa-, edad: 24, estatura: 1.85
3. Moisés Caicedo, -Mediocentro-, edad: 19, estatura: 1.88
4. Ángel Mena, -Delantero-, edad: 32, estatura: 1.75
5. Michael Estrada, -Delantero-, edad: 27, estatura: 1.93
Promedio de edades: 26,80%
Promedio de Estatura: 1,87%
BUILD SUCCESSFUL (total time: 2 minutes 31 seconds)
 */