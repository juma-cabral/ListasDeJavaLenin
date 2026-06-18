package Lista3;

import java.util.Scanner;

public class ParImparAcumulador {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;
        int somaPares = 0;
        int somaImpares = 0;

        System.out.println("Digite números positivos (ou um negativo para sair):");

        while (true) {
            num = input.nextInt();
            if (num < 0) break;

            if (num % 2 == 0) {
                System.out.println(num + " é PAR");
                somaPares += num;
            } else {
                System.out.println(num + " é ÍMPAR");
                somaImpares += num;
            }
        }

        System.out.println("\nSoma total dos pares: " + somaPares);
        System.out.println("Soma total dos ímpares: " + somaImpares);
        input.close();
    }
}
