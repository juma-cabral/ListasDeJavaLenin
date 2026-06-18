package Lista1;

import java.util.Scanner;

public class CelsiusParaFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius (°C): ");
        double c = input.nextDouble();

        double f = (9 * c + 160) / 5;

        System.out.printf("A temperatura em Fahrenheit é: %.2f°F\n", f);
        input.close();
    }
}