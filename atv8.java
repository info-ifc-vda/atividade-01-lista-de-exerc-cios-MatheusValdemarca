import java.util.Scanner;

public class atv8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valorCompra = scanner.nextDouble();

        System.out.print("Digite o valor pago: R$");
        double valorPago = scanner.nextDouble();

        if (valorPago < valorCompra) {
            System.out.println("Valor pago insuficiente. Faltam R$"+ String.format("%.2f", (valorCompra - valorPago)));
        } else if (valorPago == valorCompra) {
            System.out.println("Pagamento exato. Nao tem troco");
        } else {
            double troco = valorPago - valorCompra;
            System.out.println("Troco a ser devolvido: R$"+ String.format("%.2f", troco));
            calcularTroco(troco);
        }

        scanner.close();
    }

    public static void calcularTroco(double troco) {
        int centavos = (int) Math.round(troco * 100);

        int[] valores = {10000, 5000, 2000, 1000, 500, 200, 100, 50, 25, 10, 5, 1};
        String[] nomes = {"R$100,00", "R$50,00", "R$20,00", "R$10,00", "R$5,00", "R$2,00",
            "R$1,00", "R$0,50", "R$0,25", "R$0,10", "R$0,05", "R$0,01"
        };

        System.out.println("\nDistribuição de troco: ");
        for (int i = 0; i < valores.length; i++) {
            int quantidade = centavos / valores[i];
            if (quantidade > 0) {
                System.out.println(quantidade + " x "+ nomes[i]);
                centavos %= valores[i];
            }
        }
    }
}
