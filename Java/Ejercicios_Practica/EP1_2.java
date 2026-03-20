package Ejercicios_Practica;

import java.util.Scanner;

public class EP1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("a: ");
        double a = sc.nextDouble();

        System.out.print("to: ");
        double to = sc.nextDouble();

        System.out.print("tf: ");
        double tf = sc.nextDouble();

        double d = (1.0 / 2) * a * ((tf * tf) - (to * to));

        System.out.println("d: " + d);

        sc.close();
    }
}