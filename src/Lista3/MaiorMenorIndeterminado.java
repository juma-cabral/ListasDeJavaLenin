package Lista3;

import java.util.Scanner;

public class MaiorMenorIndeterminado {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int contador = 0;

        System.out.println("Digite números positivos (ou um negativo para finalizar):");

        while (true) {
            num = input.nextInt();
            if (num < 0) break;

            contador++;
            if (num > maior) maior = num;
            if (num < menor) menor = num;
        }

        if (contador > 0) {
            System.out.println("Maior número digitado: " + maior);
            System.out.println("Menor número digitado: " + menor);
        } else {
            System.out.println("Nenhum número positivo foi digitado.");
        }
        input.close();
    }
}
