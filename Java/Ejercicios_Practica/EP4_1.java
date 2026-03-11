package Ejercicios_Practica;

import java.util.Scanner;

public class EP4_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int serie1 = 0;
        int fibo1 = -1;
        int fibo2 = 1;
        int serie2 = 0;
        int serie3 = 0;
        int cont = 0;
        int sw = 1;

        for (int i = 1; i <= n; i++) {
            if (sw == 1) {
                System.out.print(serie1 + " ");
                cont++;
                if (cont == serie1 + 1) {
                    cont = 0;
                    sw = 2;
                }
            } else if (sw == 2) {
                serie2 = fibo1 + fibo2;
                System.out.print(serie2 + " ");
                fibo1 = fibo2;
                fibo2 = serie2;
                cont++;
                if (cont == serie1 + 1) {
                    serie1++;
                    cont = 0;
                    sw = 3;
                }
            } else if (sw == 3) {
                long facto = 1;
                for (int j = 1; j <= serie3; j++) {
                    facto = facto * j;
                }
                System.out.print(facto + " ");
                serie3++;
                sw = 1;
            }
        }
        sc.close();
    }
}