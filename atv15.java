import java.util.Random;

public class atv15 {
    public static void main(String[] args) {
        int[][] matriz = new int[7][7];
        Random rand = new Random();

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matriz[i][j] = rand.nextInt(100) + 1;
            }
        }

        int[] maiorLinha = new int[7];
        int[] menorColuna = new int[7];

        for (int j = 0; j < 7; j++) {
            menorColuna[j] = Integer.MAX_VALUE;
        }

        for (int i = 0; i < 7; i++) {
            int maior = matriz[i][0];
            for (int j = 0; j < 7; j++) {
                if (matriz[i][j] > maior) {
                    maior = matriz[i][j];
                }
                if (matriz[j][i] < menorColuna[i]) {
                    menorColuna[i] = matriz[j][i];
                }
            }
            maiorLinha[i] = maior;
        }

        System.out.println("Matriz 7x7:");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.print("\nMaior elemento de cada linha: ");
        for (int i = 0; i < 7; i++) {
            System.out.print(maiorLinha[i] + " ");
        }

        System.out.print("\nMenor elemento de cada coluna: ");
        for (int i = 0; i < 7; i++) {
            System.out.print(menorColuna[i] + " ");
        }
    }
}
