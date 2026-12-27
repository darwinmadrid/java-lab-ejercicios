/**
 * Clase 3 — Entrada de datos con Scanner
 * Pide dos enteros y muestra su media decimal. Utiliza Scanner y aplica casting antes de dividir.
 */
import java.util.Scanner;

public class Reto03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el primer número: ");
        int a = sc.nextInt();

        System.out.println("Introduce el segundo número: ");
        int b = sc.nextInt();

        double media = ((double) a + b) / 2;
        System.out.println("La media es: " + media);


    }
}