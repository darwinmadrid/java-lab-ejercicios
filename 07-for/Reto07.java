import java.util.Scanner;

public class Reto07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int inicio = sc.nextInt(); //
        int fin = sc.nextInt();     // 5
        int limite = sc.nextInt();  //
        int divisor = sc.nextInt(); //
        int contadorTotal = 0;
        int sumaTotal = 0;
        
        if ( inicio < 1 || inicio > fin || fin > 12 || limite < 1 || limite > 20 || divisor < 1 || divisor > 10) {
            System.out.println("INVALIDO");
        } else {
            /*
             * Las variables "fin" y "inicio" determina las veces que se ejecutan el "for" exterior,
             * la variable "limite" determina cuántas veces se ejecuta el interior de cada tabla.
             * La estructura de control "for" (Inicialización, Condición y Actualización),
             * y que solicitamos los valores determinantes antes de for,
             * permiten conocer cuantas repeticiones hará el programa.
             */
            for (int i = fin ; i >= inicio ; i--) {             
                int contadorParcial = 0;
                int sumaParcial = 0;
                System.out.print(i + " ");

                for (int j = 1; j <= limite; j++) {
                    int producto = j * i;
                
                    if (producto % divisor == 0) {
                        contadorParcial++;
                        sumaParcial += producto;
                    }
                }

                System.out.print(contadorParcial + " ");
                System.out.println(sumaParcial);
                sumaTotal += sumaParcial;
                contadorTotal += contadorParcial;
            }

            System.out.print("TOTAL" + " ");
            System.out.print(contadorTotal + " ");
            System.out.print(sumaTotal);
        }
    }
}
