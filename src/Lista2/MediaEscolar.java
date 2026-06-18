package Lista2;

import java.util.Scanner;

public class MediaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nota 1: "); double n1 = input.nextDouble();
        System.out.print("Nota 2: "); double n2 = input.nextDouble();
        System.out.print("Nota 3: "); double n3 = input.nextDouble();
        System.out.print("Nota 4: "); double n4 = input.nextDouble();

        double media = (n1 + n2 + n3 + n4) / 4;

        if (media >= 7.0) {
            System.out.printf("Aluno Aprovado! Média: %.2f\n", media);
        } else {
            System.out.printf("Aluno em recuperação. Média atual: %.2f\n", media);
            System.out.print("Digite a nota da recuperação: ");
            double recuperacao = input.nextDouble();

            double novaMedia = media + recuperacao;

            if (novaMedia >= 7.0) {
                System.out.printf("Aluno Aprovado na Recuperação! Nova Média: %.2f\n", novaMedia);
            } else {
                System.out.printf("Aluno Retido. Nova Média: %.2f\n", novaMedia);
            }
        }
        input.close();
    }
}
