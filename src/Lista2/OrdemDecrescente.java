package Lista2;

import java.util.Scanner;

public class OrdemDecrescente {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int n1 = input.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = input.nextInt();
        System.out.print("Digite o terceiro número: ");
        int n3 = input.nextInt();

        System.out.print("Ordem decrescente: ");
        if (n1 >= n2 && n1 >= n3) {
            if (n2 >= n3) System.out.println(n1 + ", " + n2 + ", " + n3);
            else System.out.println(n1 + ", " + n3 + ", " + n2);
        } else if (n2 >= n1 && n2 >= n3) {
            if (n1 >= n3) System.out.println(n2 + ", " + n1 + ", " + n3);
            else System.out.println(n2 + ", " + n3 + ", " + n1);
        } else {
            if (n1 >= n2) System.out.println(n3 + ", " + n1 + ", " + n2);
            else System.out.println(n3 + ", " + n2 + ", " + n1);
        }

        input.close();
    }
}
