package Lista2;

import java.util.Scanner;

public class ArmazenaSinal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        Integer a = null;
        Integer b = null;

        System.out.print("Digite um número: ");
        int num = input.nextInt();

        if (num >= 0) {
            a = num;
        } else {
            b = num;
        }

        System.out.println("\n--- Resultado ---");
        System.out.println("Variável A (Positivos): " + (a != null ? a : "vazia"));
        System.out.println("Variável B (Negativos): " + (b != null ? b : "vazia"));

        input.close();
    }
}
