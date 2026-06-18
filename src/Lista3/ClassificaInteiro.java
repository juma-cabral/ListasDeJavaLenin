package Lista3;

import java.util.Scanner;

public class ClassificaInteiro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String encerrar = "N";

        while (!encerrar.equalsIgnoreCase("S")) {
            System.out.print("\nDigite um número inteiro: ");
            int num = input.nextInt();

            String parImpar = (num % 2 == 0) ? "PAR" : "ÍMPAR";
            String posNeg;
            if (num > 0) posNeg = "POSITIVO";
            else if (num < 0) posNeg = "NEGATIVO";
            else posNeg = "NEUTRO (ZERO)";

            System.out.println("O número " + num + " é " + parImpar + " e " + posNeg + ".");

            System.out.print("Deseja encerrar o programa? (S/N): ");
            encerrar = input.next();
        }
        input.close();
    }
}
