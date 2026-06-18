package Lista1;
import java.util.Scanner;

public class ConversorDolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a cotação do dólar (Ex: 5.05): ");
        double cotacao = input.nextDouble();

        System.out.print("Digite o valor em dólares: $");
        double valorDolar = input.nextDouble();

        double valorReal = valorDolar * cotacao;

        System.out.printf("O valor em Reais é: R$ %.2f\n", valorReal);
        input.close();
    }
}