package Lista3;

import java.util.Scanner;

public class SistemaMultiOpcoes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String encerrar = "N";

        while (!encerrar.equalsIgnoreCase("S")) {
            System.out.println("\n--- SISTEMA MULTI-OPÇÕES ---");
            System.out.println("1 – Conversão de Graus Celsius em Graus Fahrenheit");
            System.out.println("2 – Conversão de Graus Fahrenheit em Graus Celsius");
            System.out.println("3 – Peso ideal do homem");
            System.out.println("4 – Peso ideal da mulher");
            System.out.print("Escolha uma opção: ");
            int opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Celsius: ");
                    double c = input.nextDouble();
                    System.out.printf("Fahrenheit: %.2f°F\n", ((9 * c + 160) / 5));
                    break;

                case 2:
                    System.out.print("Fahrenheit: ");
                    double f = input.nextDouble();
                    System.out.printf("Celsius: %.2f°C\n", ((f - 32) * 5 / 9));
                    break;

                case 3:
                case 4:
                    System.out.print("Sua altura (Ex: 1.75): ");
                    double h = input.nextDouble();
                    System.out.print("Seu peso atual em kg: ");
                    double pesoAtual = input.nextDouble();

                    double pesoIdeal = (opcao == 3) ? (72.7 * h) - 58 : (62.1 * h) - 44.7;
                    System.out.printf("Seu peso ideal calculado: %.2f kg\n", pesoIdeal);

                    if (pesoAtual > pesoIdeal) {
                        System.out.printf("Você está ACIMA do seu peso ideal em %.2f kg.\n", (pesoAtual - pesoIdeal));
                    } else if (pesoAtual < pesoIdeal) {
                        System.out.printf("Você está ABAIXO do seu peso ideal em %.2f kg.\n", (pesoIdeal - pesoAtual));
                    } else {
                        System.out.println("Você está exatamente no seu peso ideal!");
                    }
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

            System.out.print("\nDeseja encerrar o programa? (S/N): ");
            encerrar = input.next();
        }
        System.out.println("Programa encerrado com sucesso.");
        input.close();
    }
}
