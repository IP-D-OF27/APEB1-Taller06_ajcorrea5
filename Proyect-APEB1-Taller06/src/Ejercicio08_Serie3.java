/**
 * Ejercicio 08: Generar e imprimir la siguiente serie y su sumatoria:
 * sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
 * @author Andy Correa
 * @version 1.0
 */
public class Ejercicio08_Serie3 {
    public static void main(String[] args) {
        String serie = "sumatoria = ";
        double sumatoria = 0;
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                serie += "+(1/" + i + ")";
                sumatoria += (1.0 / i);
            }
            else
                {
                serie += "-(1/" + i + ")";
                sumatoria -= (1.0 / i);
            }
        }
        System.out.println(serie);
        System.out.println("El resultado de la sumatoria es:" + sumatoria);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
El resultado de la sumatoria es:-0.6456349206349207
BUILD SUCCESSFUL (total time: 0 seconds)
 */
