package Lista2;

import java.util.Scanner;

public class MenuVerificacoes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int n1 = input.nextInt();
        System.out.print("Digite o segundo número inteiro: ");
        int n2 = input.nextInt();

        int opcao = 0;
        while (opcao != 4) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 – Verificar se um é múltiplo do outro");
            System.out.println("2 – Verificar se ambos são pares");
            System.out.println("3 – Verificar se a média é >= 7");
            System.out.println("4 – Sair");
            System.out.print("Escolha uma opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    if (n2 != 0 && n1 % n2 == 0) {
                        System.out.println(n1 + " é múltiplo de " + n2);
                    } else if (n1 != 0 && n2 % n1 == 0) {
                        System.out.println(n2 + " é múltiplo de " + n1);
                    } else {
                        System.out.println("Não são múltiplos entre si.");
                    }
                    break;
                case 2:
                    if (n1 % 2 == 0 && n2 % 2 == 0) {
                        System.out.println("Ambos os números são pares.");
                    } else {
                        System.out.println("Pelo menos um dos números não é par.");
                    }
                    break;
                case 3:
                    double media = (n1 + n2) / 2.0;
                    if (media >= 7.0) {
                        System.out.printf("A média (%.2f) é maior ou igual a 7.\n", media);
                    } else {
                        System.out.printf("A média (%.2f) é menor que 7.\n", media);
                    }
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        input.close();
    }
}
