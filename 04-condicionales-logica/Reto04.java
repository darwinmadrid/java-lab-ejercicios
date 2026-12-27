/**
 * Clase 4 — Condicionales y lógica
 * Dada una nota de 0 a 10, imprime «Aprobado» si es al menos 5; en otro caso «Suspenso». Valida primero los límites.
 */
import java.util.Scanner;

public class Reto04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Para saber si aprueba");
        System.out.println("Introduzca su nota: ");
        int nota = sc.nextInt();
            if (nota < 0 || nota > 10) {
                System.err.println("Mensaje de nota no válida");
            } else if (nota >= 10) {
                System.out.println("Sobresaliente");
            } else if(nota <= 9 && nota >= 8) {
                System.out.println("Notable");
            } else if(nota <= 7 && nota >= 6) {
                System.out.println("Bien");
            } else if(nota == 5) {
                System.out.println("Suficiente");
            } else {
                System.out.println("Suspenso");
            }

    }
}