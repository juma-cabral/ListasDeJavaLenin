package Lista1;

import java.util.Scanner;

public class EstoqueMedio {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);


        System.out.print("Digite a quantidade mínima: ");
        double qtdMin = input.nextDouble();

        System.out.print("Digite a quantidade máxima: ");
        double qtdMax = input.nextDouble();

        double estoqueMedio = (qtdMin + qtdMax) / 2;

        System.out.println("O estoque médio é: " + estoqueMedio);
        input.close();
    }
}