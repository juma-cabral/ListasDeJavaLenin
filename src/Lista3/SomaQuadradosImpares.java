package Lista3;

import java.util.Scanner;

public class SomaQuadradosImpares {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = 0;

        while (num <= 0 || num >= 10) {
            System.out.print("Digite um número maior que 0 e menor que 10: ");
            num = input.nextInt();
        }

        long somaQuadrados = 0;
        int contador = 0;
        int atual = num;

        while (contador < 20) {
            if (atual % 2 != 0) {
                somaQuadrados += (atual * atual);
                contador++;
            }
            atual++;
        }

        System.out.println("A soma dos quadrados dos 20 primeiros ímpares a partir de " + num + " é: " + somaQuadrados);
        input.close();
    }
}
