package Ejercicios_Practica;

import java.util.Scanner;

public class EP1_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("vx: ");
        double vx = sc.nextDouble();

        System.out.print("vy: ");
        double vy = sc.nextDouble();

        System.out.print("vz: ");
        double vz = sc.nextDouble();

        double suma = (vx * vx) + (vy * vy) + (vz * vz);
        double v = Math.sqrt(suma);

        System.out.println("v: " + v);

        sc.close();
    }
}