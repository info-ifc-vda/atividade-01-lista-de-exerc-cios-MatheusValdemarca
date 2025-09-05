import java.util.Scanner;

public class atv13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int tamanhoVetor1 = 10;
        int tamanhoVetor2 = 5;

        int[] vetor1 = new int[tamanhoVetor1];
        int[] vetor2 = new int[tamanhoVetor2];

        System.out.println("Digite os elementos do primeiro vetor (10 números): ");
        for (int i = 0; i < tamanhoVetor1; i++) {
            vetor1[i] = scanner.nextInt();
        }

        System.out.println("Digite os elementos do segundo vetor (5 números): ");
        for (int i = 0; i < tamanhoVetor2; i++) {
            vetor2[i] = scanner.nextInt();
        }

        int[] resultado1 = new int[tamanhoVetor1];
        int[] resultado2 = new int[tamanhoVetor1];

        for (int i = 0; i < tamanhoVetor1; i++) {
            int somaPar = 0;
            if (vetor1[i] % 2 == 0) {
                for (int j = 0; j < tamanhoVetor2; j++) {
                    somaPar += vetor2[j];
                }
            }
            resultado1[i] = vetor1[i] + somaPar;
        }

        for (int i = 0; i < tamanhoVetor1; i++) {
            if (vetor1[i] % 2 != 0) {
                int contadorDivisores = 0;
                for (int j = 0; j < tamanhoVetor2; j++) {
                    if (vetor1[i] % vetor2[j] == 0) {
                        contadorDivisores++;
                    }
                }
                resultado2[i] = contadorDivisores;
            } else {
                resultado2[i] = 0;
            }
        }

        System.out.println("\nPrimeiro vetor resultante:");
        for (int i = 0; i < tamanhoVetor1; i++) {
            System.out.print(resultado1[i] + " ");
        }

        System.out.println("\nSegundo vetor resultante:");
        for (int i = 0; i < tamanhoVetor1; i++) {
            System.out.print(resultado2[i] + " ");
        }

        scanner.close();
    }
}
