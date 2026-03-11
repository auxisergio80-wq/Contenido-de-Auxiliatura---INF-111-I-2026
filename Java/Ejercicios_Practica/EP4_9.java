package Ejercicios_Practica;

import java.util.Scanner;

public class EP4_9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("N:");
        int n = scanner.nextInt();
        
        for (int i = 1; i <= n; i++) {
            System.out.print((i * i * i) + " ");
        }
        
        scanner.close();
    }
}