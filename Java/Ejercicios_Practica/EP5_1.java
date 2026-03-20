package Ejercicios_Practica;

import java.util.Scanner;

public class EP5_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        int s = 0;
        int par = 2;
        String signo = "+";

        for (int c = 1; c <= n; c++) {
            if (c == n) {
                signo = "";
            }
            System.out.print(par + " " + signo + " ");
            s = s + par;
            par = par + 2;
        }

        System.out.println();
        System.out.println("s= " + s);

        sc.close();
    }
}