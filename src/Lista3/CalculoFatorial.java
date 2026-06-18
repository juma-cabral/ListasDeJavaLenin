package Lista3;

import java.util.Scanner;

public class CalculoFatorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Quantos números deseja processar? ");
        int qtd = input.nextInt();

        for (int i = 1; i <= qtd; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int num = input.nextInt();

            long fatorial = 1;
            for (int j = 1; j <= num; j++) {
                fatorial *= j;
            }

            System.out.println("O fatorial de " + num + "! é: " + fatorial);
        }
        input.close();
    }
}
