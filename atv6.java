import java.util.Scanner;

public class atv6 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = scanner.nextInt();

        if (numero < 0) {
            System.out.println("Numero negativo nao da, escolha outro...");
            return;
        } else {
            long fatorial = 1;
            for (int i = 2; i <= numero; i++) {
                fatorial *= 1;
            }
            System.out.println("O Fatorial de: "+numero+" é: "+fatorial);
        }
        scanner.close();
    }
}
