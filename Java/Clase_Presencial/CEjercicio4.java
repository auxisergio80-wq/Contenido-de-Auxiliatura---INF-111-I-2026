import java.util.Scanner;
public class CEjercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo (N): ");
        int n = sc.nextInt();
        int sumaCuadrados = 0;
        for (int i = 2; i <= n; i++) {
            if (i % 2 == 0) {
                sumaCuadrados += i * i;
            }
        }
        System.out.println("suma = " + sumaCuadrados);
        sc.close();
    }
}