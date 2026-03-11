package Ejercicios_Practica;

import java.util.Scanner;

public class EP4_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        
        int num1 = 1;
        int num2 = 3;
        int aux = 1;
        int sw = 1;
        int cont = 1;
        
        for (int i = 1; i <= n; i++) {
            if (sw == 1) {
                System.out.print(num1 + " ");
                num1 = num1 + aux;
                cont += 1;
                
                if (cont == 2) {
                    cont = 0;
                    aux += 1;
                }
                sw = 0;
            } else {
                System.out.print(num2 + " ");
                num2 = num2 + 3;
                sw = 1;
            }
        }
        
        scanner.close();
    }
}