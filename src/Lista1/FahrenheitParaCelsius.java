package Lista1;

import java.util.Scanner;

public class FahrenheitParaCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a temperatura em Fahrenheit (°F): ");
        double f = input.nextDouble();

        double c = (f - 32) * 5 / 9;

        System.out.printf("A temperatura em Celsius é: %.2f°C\n", c);
        input.close();
    }
}
