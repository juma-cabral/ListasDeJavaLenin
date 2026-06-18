package Lista2;

import java.util.Scanner;

public class TrocaValores {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        int a = input.nextInt();
        System.out.print("Digite o valor de B: ");
        int b = input.nextInt();

        // Lógica de troca usando uma variável temporária
        int temp = a;
        a = b;
        b = temp;

        System.out.println("\nValores trocados:");
        System.out.println("A agora vale: " + a);
        System.out.println("B agora vale: " + b);

        input.close();
    }
}
