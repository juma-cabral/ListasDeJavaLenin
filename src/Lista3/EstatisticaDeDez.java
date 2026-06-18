package Lista3;
import java.util.Scanner;

public class EstatisticaDeDez {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int soma = 0;

        System.out.println("Digite 10 valores inteiros e positivos:");
        for (int i = 1; i <= 10; i++) {
            int num = -1;
            while (num < 0) {
                System.out.print(i + "º valor: ");
                num = input.nextInt();
                if (num < 0) System.out.println("Apenas números positivos!");
            }

            soma += num;
            if (num > maior) maior = num;
            if (num < menor) menor = num;
        }

        double media = soma / 10.0;

        System.out.println("\n--- Resultados ---");
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
        System.out.printf("Média dos valores: %.2f\n", media);

        input.close();
    }
}