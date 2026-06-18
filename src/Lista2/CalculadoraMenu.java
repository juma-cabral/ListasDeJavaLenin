package Lista2;

import java.util.Scanner;

public class CalculadoraMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1 – Adição");
        System.out.println("2 – Subtração");
        System.out.println("3 – Multiplicação");
        System.out.println("4 – Divisão");
        System.out.print("Escolha a opção: ");
        int opcao = input.nextInt();

        System.out.print("Digite o primeiro valor: ");
        double v1 = input.nextDouble();
        System.out.print("Digite o segundo valor: ");
        double v2 = input.nextDouble();

        switch (opcao) {
            case 1:
                System.out.println("Resultado: " + (v1 + v2));
                break;
            case 2:
                System.out.println("Resultado: " + (v1 - v2));
                break;
            case 3:
                System.out.println("Resultado: " + (v1 * v2));
                break;
            case 4:
                if (v2 != 0) {
                    System.out.println("Resultado: " + (v1 / v2));
                } else {
                    System.out.println("Erro: Divisão por zero.");
                }
                break;
            default:
                System.out.println("Opção inválida.");
        }
        input.close();
    }
}
