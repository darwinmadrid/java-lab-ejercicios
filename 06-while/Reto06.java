/**
 * Clase 6 — Bucles while
 * Imprime los números pares del 2 al 20 usando while.
 */
import java.util.Locale;
import java.util.Scanner;

public class Reto06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int suma = 0;
        int contador = 0;
        int invalido = 0;
        int racha = 0;
        int maxima = 0;
        double media;
        

        while (n != -1) {
            if (n > 0 && n <= 10000) {
                suma += n;
                contador++;
                racha++;
                if (racha > maxima) {
                    maxima = racha;
                }
            } else {
                racha = 0;
                invalido++;
            }

            n = sc.nextInt();
        }
        if (contador > 0) {
            media = (double) suma / contador;
        } else {
            media = 0;
        }

        System.out.printf(Locale.forLanguageTag("es-ES"), "%d %d %d %.2f %d%n", contador, invalido, suma, media, maxima);

        
    }
}
