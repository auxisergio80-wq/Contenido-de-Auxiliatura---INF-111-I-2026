package Ejercicios_Practica;

import java.util.Scanner;

public class EP3_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("n: ");
            n = sc.nextInt();
        } while (n < 1 || n > 10);

        for (int c = 1; c <= 10; c++) {
            System.out.println(n + " X " + c + " = " + (n * c));
        }

        sc.close();
    }
}