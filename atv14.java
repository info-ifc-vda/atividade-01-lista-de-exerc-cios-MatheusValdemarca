import java.util.Scanner;

public class atv14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] codigos = new int[10];
        double[] saldos = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o código da conta " + (i + 1) + ": ");
            codigos[i] = scanner.nextInt();
            System.out.print("Digite o saldo da conta " + codigos[i] + ": ");
            saldos[i] = scanner.nextDouble();
        }

        int opcao;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Efetuar depósito");
            System.out.println("2. Efetuar saque");
            System.out.println("3. Consultar o ativo bancário (soma de todos os saldos)");
            System.out.println("4. Finalizar programa");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o código da conta para depósito: ");
                    int codigoDeposito = scanner.nextInt();
                    System.out.print("Digite o valor do depósito: ");
                    double valorDeposito = scanner.nextDouble();
                    
                    boolean contaEncontradaDeposito = false;
                    for (int i = 0; i < 10; i++) {
                        if (codigos[i] == codigoDeposito) {
                            saldos[i] += valorDeposito;
                            System.out.println("Depósito efetuado com sucesso! Novo saldo: R$ " + saldos[i]);
                            contaEncontradaDeposito = true;
                            break;
                        }
                    }
                    if (!contaEncontradaDeposito) {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 2:
                    System.out.print("Digite o código da conta para saque: ");
                    int codigoSaque = scanner.nextInt();
                    System.out.print("Digite o valor do saque: ");
                    double valorSaque = scanner.nextDouble();
                    
                    boolean contaEncontradaSaque = false;
                    for (int i = 0; i < 10; i++) {
                        if (codigos[i] == codigoSaque) {
                            if (saldos[i] >= valorSaque) {
                                saldos[i] -= valorSaque;
                                System.out.println("Saque efetuado com sucesso! Novo saldo: R$ " + saldos[i]);
                            } else {
                                System.out.println("Saldo insuficiente para saque.");
                            }
                            contaEncontradaSaque = true;
                            break;
                        }
                    }
                    if (!contaEncontradaSaque) {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 3:
                    double totalAtivo = 0;
                    for (int i = 0; i < 10; i++) {
                        totalAtivo += saldos[i];
                    }
                    System.out.println("O ativo bancário (soma de todos os saldos) é: R$ " + totalAtivo);
                    break;

                case 4:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 4);

        scanner.close();
    }
}
