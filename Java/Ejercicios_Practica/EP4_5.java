package Ejercicios_Practica;

import java.util.Scanner;

public class EP4_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        
        int num = 1;
        int primo = 2;
        int aux = primo;
        
        for (int i = 1; i <= n; i++) {
            System.out.print(num + " ");
            num = num + aux;
            
            int cont = 0;
            while (cont != 2) {
                primo += 1;
                for (int j = 1; j <= primo; j++) {
                    if (primo % j == 0) {
                        cont += 1;
                    }
                }
                if (cont > 2) {
                    cont = 0;
                }
            }
            aux = primo % 10;
        }
        
        scanner.close();
    }
}