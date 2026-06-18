package Lista3;

import java.util.Scanner;

public class MenuAritmeticoLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String encerrar = "N";

        while (encerrar.equalsIgnoreCase("N")) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 – Adição");
            System.out.println("2 – Subtração");
            System.out.println("3 – Multiplicação");
            System.out.println("4 – Divisão");
            System.out.print("Informe a opção: ");
            int opcao = input.nextInt();

            System.out.print("Digite o primeiro número: ");
            double n1 = input.nextDouble();
            System.out.print("Digite o segundo número: ");
            double n2 = input.nextDouble();

            switch (opcao) {
                case 1: System.out.println("Resultado: " + (n1 + n2)); break;
                case 2: System.out.println("Resultado: " + (n1 - n2)); break;
                case 3: System.out.println("Resultado: " + (n1 * n2)); break;
                case 4:
                    if (n2 != 0) System.out.println("Resultado: " + (n1 / n2));
                    else System.out.println("Erro: Divisão por zero.");
                    break;
                default: System.out.println("Opção inválida.");
            }

            System.out.print("Deseja encerrar o programa? (S/N): ");
            encerrar = input.next();
        }
        System.out.println("Programa finalizado.");
        input.close();
    }
}
