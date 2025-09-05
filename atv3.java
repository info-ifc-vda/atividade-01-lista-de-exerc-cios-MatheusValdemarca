import java.util.Scanner;

public class atv3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura dos ângulos
        System.out.print("Digite o ângulo A (em graus): ");
        double anguloA = scanner.nextDouble();

        System.out.print("Digite o ângulo B (em graus): ");
        double anguloB = scanner.nextDouble();

        System.out.print("Digite o ângulo C (em graus): ");
        double anguloC = scanner.nextDouble();

        // Verifica se a soma dos ângulos é igual a 180°
        if (Math.abs((anguloA + anguloB + anguloC) - 180.0) > 0.01) {
            System.out.println("Os ângulos informados não formam um triângulo válido (a soma deve ser 180°).");
            return;
        }

        // Classificação quanto aos ângulos
        String tipoAngulo;

        if (anguloA == 90 || anguloB == 90 || anguloC == 90) {
            tipoAngulo = "Retângulo";
        } else if (anguloA > 90 || anguloB > 90 || anguloC > 90) {
            tipoAngulo = "Obtusângulo";
        } else {
            tipoAngulo = "Acutângulo";
        }

        // Leitura dos lados
        System.out.print("Digite o lado AB: ");
        double ladoAB = scanner.nextDouble();

        System.out.print("Digite o lado BC: ");
        double ladoBC = scanner.nextDouble();

        System.out.print("Digite o lado CA: ");
        double ladoCA = scanner.nextDouble();

        // Verifica se os lados formam um triângulo válido (desigualdade triangular)
        if ((ladoAB + ladoBC <= ladoCA) || (ladoAB + ladoCA <= ladoBC) || (ladoBC + ladoCA <= ladoAB)) {
            System.out.println("Os lados informados não formam um triângulo válido.");
            return;
        }

        // Classificação quanto aos lados
        String tipoLado;

        if (ladoAB == ladoBC && ladoBC == ladoCA) {
            tipoLado = "Equilátero";
        } else if (ladoAB == ladoBC || ladoAB == ladoCA || ladoBC == ladoCA) {
            tipoLado = "Isósceles";
        } else {
            tipoLado = "Escaleno";
        }

        // Exibe o resultado
        System.out.println("O triângulo é " + tipoAngulo + " e " + tipoLado + ".");

        scanner.close();
    }
}
