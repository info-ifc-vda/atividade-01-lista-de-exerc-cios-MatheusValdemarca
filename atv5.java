import java.util.Scanner;

public class atv5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int NUM_TIMES = 5;
        final int JOGADORES_POR_TIME = 11;
        final int TOTAL_JOGADORES = NUM_TIMES * JOGADORES_POR_TIME;

        int jogadoresMenor18 = 0;
        double somaAlturas = 0.0;
        int jogadoresMais80kg = 0;

        for (int time = 1; time <= NUM_TIMES; time++) {
            int somaIdadesTime = 0;

            System.out.println("Time " + time);

            for (int jogador = 1; jogador <= JOGADORES_POR_TIME; jogador++) {
                System.out.println("Jogador " + jogador + ":");

                System.out.print("Idade: ");
                int idade = scanner.nextInt();

                System.out.print("Peso (kg): ");
                double peso = scanner.nextDouble();

                System.out.print("Altura (m): ");
                double altura = scanner.nextDouble();

                if (idade < 18) {
                    jogadoresMenor18++;
                }

                somaIdadesTime += idade;

                somaAlturas += altura;

                if (peso > 80) {
                    jogadoresMais80kg++;
                }
            }

            double mediaIdadeTime = (double) somaIdadesTime / JOGADORES_POR_TIME;
            System.out.printf("📌 Média de idades do Time %d: %.2f anos%n", time, mediaIdadeTime);
            System.out.println("--------------------------------------------------");
        }

        double mediaAlturas = somaAlturas / TOTAL_JOGADORES;

        double porcentagemMais80kg = (jogadoresMais80kg * 100.0) / TOTAL_JOGADORES;

        System.out.println("\n===== RESULTADOS FINAIS DO CAMPEONATO =====");
        System.out.println("👶 Jogadores com menos de 18 anos: " + jogadoresMenor18);
        System.out.printf("📏 Média de altura de todos os jogadores: %.2f m%n", mediaAlturas);
        System.out.printf("⚖️ Porcentagem de jogadores com mais de 80kg: %.2f%%%n", porcentagemMais80kg);

        scanner.close();
    }
}
