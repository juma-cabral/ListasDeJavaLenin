package Lista3;

import java.util.Scanner;

public class MediaTurmaDesconhecida {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalAlunos = 0;
        double somaNotas = 0;
        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {
            System.out.print("Digite a matrícula do aluno: ");
            String matricula = input.next();

            System.out.print("Digite a nota da prova: ");
            double nota = input.nextDouble();

            somaNotas += nota;
            totalAlunos++;

            System.out.print("Deseja inserir dados de outro aluno? (S/N): ");
            continuar = input.next();
        }

        if (totalAlunos > 0) {
            double media = somaNotas / totalAlunos;
            System.out.printf("\nMédia geral da turma (de %d alunos): %.2f\n", totalAlunos, media);
        } else {
            System.out.println("Nenhum dado foi inserido.");
        }
        input.close();
    }
}
