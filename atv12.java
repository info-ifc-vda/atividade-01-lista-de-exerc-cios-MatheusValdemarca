import java.util.Scanner;

public class atv12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] vetor1 = new int[10];
        int[] vetor2 = new int[10];
        
        System.out.println("Digite 10 números para o primeiro vetor:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            vetor1[i] = scanner.nextInt();
        }
        
        System.out.println("\nDigite 10 números para o segundo vetor:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            vetor2[i] = scanner.nextInt();
        }

        int[] resultado = new int[20];
        int indexResultado = 0;

        for (int i = 0; i < 10; i++) {
            boolean comum = false;
            for (int j = 0; j < 10; j++) {
                if (vetor1[i] == vetor2[j]) {
                    comum = true;
                    break;
                }
            }
            if (!comum) {
                resultado[indexResultado++] = vetor1[i];
            }
        }

        for (int i = 0; i < 10; i++) {
            boolean comum = false;
            for (int j = 0; j < 10; j++) {
                if (vetor2[i] == vetor1[j]) {
                    comum = true;
                    break;
                }
            }
            if (!comum) {
                resultado[indexResultado++] = vetor2[i];
            }
        }

        System.out.println("\nNúmeros não comuns entre os vetores:");
        for (int i = 0; i < indexResultado; i++) {
            System.out.print(resultado[i] + " ");
        }

        scanner.close();
    }
}
