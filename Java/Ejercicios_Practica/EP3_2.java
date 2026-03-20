package Ejercicios_Practica;

import java.util.Scanner;

public class EP3_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("n: ");
            n = sc.nextInt();
        } while (n < 0 || n >= 1024);

        int binario = 0;
        int potencia = 1;

        while (n >= 2) {
            binario = binario + ((n % 2) * potencia);
            potencia = potencia * 10;
            n = n / 2;
        }

        binario = binario + (n * potencia);

        System.out.println("binario: " + binario);

        sc.close();
    }
}