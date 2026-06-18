package Lista4;

import java.util.Scanner;

public class ContadorPalavras {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um texto: ");
        String texto = input.nextLine();

        int totalCaracteres = texto.length();
        int totalPalavras = 0;

        // Remove espaços extras nas pontas e divide por qualquer sequência de espaços em branco
        String[] palavras = texto.trim().split("\\s+");

        // Se o texto estiver vazio ou apenas com espaços, o split pode retornar um array com um elemento vazio
        if (palavras.length == 1 && palavras[0].isEmpty()) {
            totalPalavras = 0;
        } else {
            totalPalavras = palavras.length;
        }

        System.out.println("Número de caracteres total: " + totalCaracteres);
        System.out.println("Número de palavras: " + totalPalavras);

        input.close();
    }
}