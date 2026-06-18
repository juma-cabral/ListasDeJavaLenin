package Lista2;

import java.util.Scanner;

public class MaiorMenorValidados {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = 0, b = 0, c = 0;


        while (a <= 0) {
            System.out.print("Digite o valor de 'a' (maior que 0): ");
            a = input.nextInt();
            if (a <= 0) System.out.println("Valor inválido!");
        }
        while (b <= 0) {
            System.out.print("Digite o valor de 'b' (maior que 0): ");
            b = input.nextInt();
            if (b <= 0) System.out.println("Valor inválido!");
        }
        while (c <= 0) {
            System.out.print("Digite o valor de 'c' (maior que 0): ");
            c = input.nextInt();
            if (c <= 0) System.out.println("Valor inválido!");
        }

        // Encontrar maior e menor
        int maior = Math.max(a, Math.max(b, c));
        int menor = Math.min(a, Math.min(b, c));

        System.out.println("\nMenor multiplicado pelo maior: " + (menor * maior));
        System.out.println("Maior dividido pelo menor: " + ((double) maior / menor));

        input.close();
    }
}