import java.util.Scanner;

public class Reto05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad = sc.nextInt();
        int entradas =sc.nextInt();
        int sesion = sc.nextInt();
        double resultado;
        
        if (edad < 0 || edad > 120 || entradas < 1 || entradas > 8 || sesion < 1 || sesion > 2) {
            System.out.println("INVALIDO");
        } else {
            if (edad <= 17) {
                resultado = entradas * 5;
            } else if (edad >=65 ) {
                resultado = entradas * 6;
            } else {
                resultado = entradas * 10;
            }

            if (sesion == 2) {
                resultado += entradas * 2;
            }

            if (entradas >= 4) {
                double descuento = resultado * 0.10;
                resultado -= descuento;
            }


            System.out.printf("%.2f", resultado);   

        }

    }
}
