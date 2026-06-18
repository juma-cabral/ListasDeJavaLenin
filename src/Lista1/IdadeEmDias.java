package Lista1;

import java.util.Scanner;

public class IdadeEmDias {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite sua idade informando os anos, meses e dias.");

        System.out.print("Anos: ");
        int anos = input.nextInt();

        System.out.print("Meses: ");
        int meses = input.nextInt();

        System.out.print("Dias: ");
        int dias = input.nextInt();

        int totalDias = (anos * 365) + (meses * 30) + dias;

        System.out.println("A idade expressa apenas em dias é: " + totalDias + " dias.");
        input.close();
    }
}
