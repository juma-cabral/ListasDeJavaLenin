package Lista1;

import java.util.Scanner;

public class VolumeLata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o raio da lata (R): ");
        double raio = input.nextDouble();

        System.out.print("Digite a altura da lata (A): ");
        double altura = input.nextDouble();

        double volume = 3.14159 * raio * raio * altura;

        System.out.printf("O volume da lata de óleo é: %.4f\n", volume);
        input.close();
    }
}
