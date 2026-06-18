package Lista1;

import java.util.Scanner;

public class AutonomiaViagem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o tempo gasto na viagem (em horas): ");
        double tempo = input.nextDouble();

        System.out.print("Digite a velocidade média (em Km/h): ");
        double velocidade = input.nextDouble();

        double distancia = tempo * velocidade;
        double litrosUsados = distancia / 12.0;

        System.out.println("\n--- Relatório da Viagem ---");
        System.out.printf("Velocidade Média: %.2f Km/h\n", velocidade);
        System.out.printf("Tempo Gasto     : %.2f horas\n", tempo);
        System.out.printf("Distância       : %.2f Km\n", distancia);
        System.out.printf("Combustível     : %.2f Litros\n", litrosUsados);

        input.close();
    }
}
