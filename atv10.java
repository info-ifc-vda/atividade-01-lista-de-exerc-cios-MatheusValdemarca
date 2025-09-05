import java.util.Scanner;

public class atv10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidadePrimos = 0;

        System.out.println("Digite 10 números inteiros:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            int numero = scanner.nextInt();

            if (ehPrimo(numero)) {
                quantidadePrimos++;
            }
        }

        System.out.println("\nQuantidade de números primos digitados: " + quantidadePrimos);

        scanner.close();
    }

    public static boolean ehPrimo(int n) {
        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}
