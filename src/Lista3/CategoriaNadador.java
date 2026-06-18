package Lista3;

import java.util.Scanner;

public class CategoriaNadador {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a idade do nadador: ");
        int idade = input.nextInt();

        if (idade >= 5 && idade <= 7) {
            System.out.println("Categoria: Infantil A");
        } else if (idade >= 8 && idade <= 11) {
            System.out.println("Categoria: Infantil B");
        } else if (idade >= 12 && idade <= 13) { // Correção de sintaxe para a variável idade
            System.out.println("Categoria: Juvenil A");
        } else if (idade >= 14 && idade <= 17) {
            System.out.println("Categoria: Juvenil B");
        } else if (idade >= 18) {
            System.out.println("Categoria: Adultos");
        } else {
            System.out.println("Idade abaixo da mínima permitida (5 anos).");
        }
        input.close();
    }
}
