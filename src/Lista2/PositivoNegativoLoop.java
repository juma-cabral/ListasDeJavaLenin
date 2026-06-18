package Lista2;

import java.util.Scanner;

public class PositivoNegativoLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {
            System.out.print("Digite um número inteiro: ");
            int num = input.nextInt();

            if (num >= 0) {
                System.out.println("O número é POSITIVO.");
            } else {
                System.out.println("O número é NEGATIVO.");
            }

            System.out.print("Deseja continuar? (S/N): ");
            continuar = input.next();
        }

        System.out.println("Programa encerrado.");
        input.close();
    }
}