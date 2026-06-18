package Lista2;

import java.util.Scanner;

public class DiferencaMaiorMenor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int n1 = input.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = input.nextInt();

        int diferenca = (n1 > n2) ? (n1 - n2) : (n2 - n1);

        System.out.println("A diferença do maior para o menor é: " + diferenca);
        input.close();
    }
}