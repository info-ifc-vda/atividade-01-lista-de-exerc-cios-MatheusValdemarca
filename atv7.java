import java.util.Scanner;

public class atv7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo numero: ");
        int num2 = scanner.nextInt();

        int inicio = Math.min(num1, num2);
        int fim = Math.max(num1, num2);

        System.out.println("\nFatoriais dos dois numeros entre "+inicio+" e "+fim+": ");
        for (int i = inicio; i <= fim; i++) {
            if (i< 0) {
                System.out.println("Fatorial nao funciona para o"+i+" pois é um numero negativo");
            } else {
                System.out.println(i+"! =" + calcularFatorial(i));
            }
        }
        scanner.close();
    }

    public static long calcularFatorial(int n) {
        long fatorial = 1;
        for (int i = 2; i < n; i++) {
            fatorial *= i;
        }
        return fatorial;
    }
}
