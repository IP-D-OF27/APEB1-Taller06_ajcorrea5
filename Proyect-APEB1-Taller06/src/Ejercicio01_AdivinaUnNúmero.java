import java.util.Random;
import java.util.Scanner;
/**
 * Ejercicio 01: Dada la dinámica de juego computacional, programar una solución 
 * que genere un número entero aleatorio entre 1-N, y solicite al usuario lo 
 * adivine; dé pistas si es que el usuario falla, advirtiendo la cantidad de 
 * intentos restantes. Si es que no logra adivinar, muestre el mensaje "GAME 
 * OVER".
 * @author Andy Correa
 * @version 1.0
 */
public class Ejercicio01_AdivinaUnNúmero {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random();
        int numAle = ale.nextInt(21);
        int numAdv = 0, inten = 1;
        System.out.println("Cuantos intentos necesitas: ");
        int intentos = tcl.nextInt();
        while(inten <= intentos){
            System.out.println("Adivina (0-20): ");
            numAdv = tcl.nextInt();
            if (numAdv == numAle)
            {
                System.out.println("Felicidades");
                break;
            }
            else
                System.out.println("No adivinaste: ");
            inten++;
        }
        if (numAdv != numAle)
            System.out.println("\nGAME OVER");
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Cuantos intentos necesitas: 
4
Adivina (0-20): 
10
No adivinaste: 
Adivina (0-20): 
5
No adivinaste: 
Adivina (0-20): 
15
No adivinaste: 
Adivina (0-20): 
19
No adivinaste: 

GAME OVER
BUILD SUCCESSFUL (total time: 27 seconds)
 */