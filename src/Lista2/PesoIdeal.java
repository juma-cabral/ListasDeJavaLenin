package Lista2;

import java.util.Scanner;

public class PesoIdeal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a altura (Ex: 1.75): ");
        double h = input.nextDouble();

        System.out.print("Digite o sexo (M para Masculino / F para Feminino): ");
        char sexo = input.next().toUpperCase().charAt(0);

        double pesoIdeal = 0;
        boolean valido = true;

        if (sexo == 'M') {
            pesoIdeal = (72.7 * h) - 58;
        } else if (sexo == 'F') {
            pesoIdeal = (62.1 * h) - 44.7;
        } else {
            System.out.println("Sexo informado inválido.");
            valido = false;
        }

        if (valido) {
            System.out.printf("O peso ideal para essa pessoa é: %.2f kg\n", pesoIdeal);
        }

        input.close();
    }
}
