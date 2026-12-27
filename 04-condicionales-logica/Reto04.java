/**
 * Clase 4 — Condicionales y lógica
 * Dada una nota de 0 a 10, imprime «Aprobado» si es al menos 5; en otro caso «Suspenso». Valida primero los límites.
 */
import java.util.Locale;
import java.util.Scanner;

public class Reto04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Para saber si aprueba");
        System.out.println("Introduzca su nota: ");
        double nota = sc.nextDouble();
        if (nota < 0.0 || nota > 10.0) {
            System.err.println("Mensaje de nota no válida");
        } else if (nota >= 5.0) {
            System.out.println("«Aprobado»");
        } else {
            System.out.println("«Suspenso»");
        }
        System.out.println(Locale.getDefault());

    }
}