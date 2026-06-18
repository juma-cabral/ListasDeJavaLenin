package Lista2;

import java.util.Scanner;

public class ModuloNumero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int x = input.nextInt();

        int modulo = (x >= 0) ? x : x * (-1);

        System.out.println("O módulo do número é: " + modulo);
        input.close();
    }
}