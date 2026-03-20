package Ejercicios_Practica;

import java.util.Scanner;

public class EP5_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        System.out.print("x: ");
        double x = sc.nextDouble();

        double s = 0;
        int fibo1 = -1;
        int fibo2 = 1;
        int den = 1;
        int aux = 2;
        int aux2 = 2;
        int cont = 0;
        String signo = "+";

        for (int c = 1; c <= n; c++) {
            int fibo3 = fibo1 + fibo2;
            System.out.print(x + " ** " + fibo3 + " / " + den + " " + signo + " ");
            s = s + (Math.pow(x, fibo3) / den);
            fibo1 = fibo2;
            fibo2 = fibo3;
            cont++;
            if (cont == aux2) {
                den += aux;
                aux2 += aux;
                aux = aux * (-1);
                cont = 0;
            }
        }

        System.out.println();
        System.out.println("s: " + s);

        sc.close();
    }
}