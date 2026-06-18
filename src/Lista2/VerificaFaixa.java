package Lista2;

import java.util.Scanner;

public class VerificaFaixa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int valor = input.nextInt();

        if (valor >= 0 && valor <= 9) {
            System.out.println("Valor válido");
        } else {
            System.out.println("Valor inválido");
        }
        input.close();
    }
}