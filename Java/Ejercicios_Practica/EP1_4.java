package Ejercicios_Practica;

import java.util.Scanner;

public class EP1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double h = sc.nextDouble();
        double k = sc.nextDouble();
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        double r = Math.sqrt(((x - h) * (x - h)) + ((y - k) * (y - k)));

        System.out.println(r);

        sc.close();
    }
}