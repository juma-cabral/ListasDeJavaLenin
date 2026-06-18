package Lista2;

import java.util.Scanner;

public class CompararNumeros {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int n1 = input.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = input.nextInt();

        if (n1 == n2) {
            System.out.println("Os dois números são iguais.");
        } else if (n1 > n2) {
            System.out.println("Maior: " + n1 + " | Menor: " + n2);
        } else {
            System.out.println("Maior: " + n2 + " | Menor: " + n1);
        }
        input.close();
    }
}
