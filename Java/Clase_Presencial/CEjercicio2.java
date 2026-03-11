import java.util.Scanner;
public class CEjercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        do {
            System.out.println("Ingrese A (múltiplo) y B (límite):");
            a = sc.nextInt();
            b = sc.nextInt();
            if (a > b) {
                System.out.println("Error: A debe ser menor o igual a B.");
            }
        } while (a > b);
        int cont = 0;
        int aAux = a;
        int actual = a;
        System.out.println("Múltiplos encontrados:");
        while (actual <= b) {
            System.out.print(actual + " ");
            actual += aAux;
            cont++;
        }
        System.out.println("\nCantidad: " + cont);
        sc.close();
    }
}