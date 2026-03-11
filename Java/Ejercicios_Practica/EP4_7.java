package Ejercicios_Practica;

import java.util.Scanner;

public class EP4_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        
        int fibo1 = 1;
        int fibo2 = 0;
        int num = 1;
        
        for (int i = 1; i <= n; i++) {
            System.out.print(num + " ");
            
            if (num == fibo1 + fibo2) {
                int fibo3 = fibo1 + fibo2;
                fibo1 = fibo2;
                fibo2 = fibo3;
                num = 1;
            } else {
                num += 1;
            }
        }
        
        scanner.close();
    }
}