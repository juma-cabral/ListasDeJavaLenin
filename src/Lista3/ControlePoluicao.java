package Lista3;

import java.util.Scanner;

public class ControlePoluicao {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String encerrar = "N";

        while (!encerrar.equalsIgnoreCase("S")) {
            System.out.print("\nDigite o índice de poluição medido: ");
            double indice = input.nextDouble();

            if (indice >= 0.05 && indice <= 0.25) {
                System.out.println("Índice aceitável. Sem notificações.");
            } else if (indice >= 0.3 && indice < 0.4) {
                System.out.println("ALERTA: Indústrias do 1º grupo intimadas a suspender as atividades!");
            } else if (indice >= 0.4 && indice < 0.5) {
                System.out.println("ALERTA MÁXIMO: Indústrias do 1º e 2º grupo intimadas a suspender as atividades!");
            } else if (indice >= 0.5) {
                System.out.println("PERIGO: Todos os grupos industriais devem paralisar as atividades imediatamente!");
            } else {
                System.out.println("Índice fora da escala padrão.");
            }

            System.out.print("Deseja encerrar o programa? (S/N): ");
            encerrar = input.next();
        }
        input.close();
    }
}
