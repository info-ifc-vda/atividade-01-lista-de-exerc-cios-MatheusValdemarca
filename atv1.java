import java.util.Scanner;

public class atv1 {
    public static void main (String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Digite o numero de horas trabalhadas: ");
        double horasTrabalhadas = input.nextDouble();

        System.out.print("Digite o valor da hora trabalhada: ");
        double valorHora = input.nextDouble();

        double salarioBruto = horasTrabalhadas * valorHora;
        double imposto = salarioBruto * 0.30;
        double salarioLiquido = salarioBruto - imposto;

        System.out.println("\n----Resultado----");
        System.out.printf("Salario Bruto: r$ %.2f\n", salarioBruto);
        System.out.printf("Imposto (30%): R$ %.2f\n", imposto);
        System.out.printf("Salario a receber: R$ %.2f\n", salarioLiquido);

        input.close();
    }
}