import java.util.Scanner;
public class CEjercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo (N): ");
        int n = sc.nextInt();
        int suma = 0;
        for (int i = 2; i <= n; i += 2) {
            suma += i * i;
        }
        System.out.println("Suma de los cuadrados de pares: " + suma);
        sc.close();
    }
}