package Lista3;

import java.util.Scanner;

public class HorasOperario {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String encerrar = "N";

        while (!encerrar.equalsIgnoreCase("S")) {
            System.out.print("\nDigite o código do operário: ");
            String c = input.next();

            System.out.print("Digite o número de horas trabalhadas: ");
            double n = input.nextDouble();

            double e = 0;
            double salarioTotal = 0;

            if (n > 50) {
                e = (n - 50) * 20.0;
                salarioTotal = (50 * 10.0) + e;
            } else {
                salarioTotal = n * 10.0;
            }

            System.out.printf("Código: %s | Salário Excedente: R$ %.2f | Salário Total: R$ %.2f\n", c, e, salarioTotal);

            System.out.print("Deseja encerrar o programa? (S/N): ");
            encerrar = input.next();
        }
        input.close();
    }
}
