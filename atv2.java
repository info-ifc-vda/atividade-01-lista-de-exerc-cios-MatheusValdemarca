import java.util.Scanner;

public class atv2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Informe o valor do salário mínimo: R$ ");
        double salarioMinimo = scanner.nextDouble();

        System.out.print("Informe a quantidade de quilowatts consumidos: ");
        double quilowattsConsumidos = scanner.nextDouble();

        // Cálculos
        double valorPorQuilowatt = salarioMinimo * 0.01;
        double valorTotal = valorPorQuilowatt * quilowattsConsumidos;

        // Saídas
        System.out.printf("Valor de cada quilowatt: R$ %.2f%n", valorPorQuilowatt);
        System.out.printf("Valor total a ser pago: R$ %.2f%n", valorTotal);

        scanner.close();
    }
}
