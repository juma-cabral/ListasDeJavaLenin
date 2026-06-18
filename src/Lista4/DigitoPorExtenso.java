package Lista4;

import java.util.Scanner;

public class DigitoPorExtenso {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entre com o número: ");
        String numeroStr = input.next();

        String[] extenso = {"zero", "um", "dois", "três", "quatro", "cinco", "seis", "sete", "oito", "nove"};
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < numeroStr.length(); i++) {
            char c = numeroStr.charAt(i);

            if (Character.isDigit(c)) {
                int digito = Character.getNumericValue(c);
                resultado.append(extenso[digito]);

                // Adiciona a vírgula para separar, exceto no último dígito
                if (i < numeroStr.length() - 1) {
                    resultado.append(", ");
                }
            }
        }

        System.out.println("Resultado: " + resultado.toString());
        input.close();
    }
}
