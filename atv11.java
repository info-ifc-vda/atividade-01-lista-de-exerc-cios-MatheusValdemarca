import java.util.Scanner;

public class atv11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int cont = 0;
        for (;;) {
            System.out.print("Digite um numero: (0 ou negativo para finalizar): ");
            double valor = scanner.nextDouble();
            if (valor <= 0) {
                System.out.println("Finalizando...");
                break;
            }
            
            if (cont % 20 == 0) {
                System.out.printf("%-15s%-15s%-15s\n", "Valor", "Cubo", "Raiz Quadrada");
                System.out.println("------------------------------------------");
            }
            
            double cubo = Math.pow(valor, 3);
            double raiz = Math.sqrt(valor);
            
            System.out.printf("%-15.2f%-15.2f%-15.2f\n", valor, cubo, raiz);
            cont++;
        }
        scanner.close();
    }
}