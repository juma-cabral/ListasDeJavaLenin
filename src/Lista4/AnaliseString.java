package Lista4;

import java.util.Scanner;

public class AnaliseString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite uma string: ");
        String s = input.nextLine();

        // a) Número de caracteres
        int numCaracteres = s.length();

        // b) Em maiúsculo
        String maiusculo = s.toUpperCase();

        // c) Número de vogais e f) Número de dígitos
        int vogais = 0;
        int digitos = 0;
        String sMinusculo = s.toLowerCase();

        for (int i = 0; i < s.length(); i++) {
            char c = sMinusculo.charAt(i);
            // Conta vogais
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vogais++;
            }
            // Conta dígitos
            if (Character.isDigit(c)) {
                digitos++;
            }
        }

        // d) Começa com "UNI" (ignora case)
        boolean comecaUni = sMinusculo.startsWith("uni");

        // e) Termina com "RIO" (ignora case)
        boolean terminaRio = sMinusculo.endsWith("rio");

        // g) É um palíndromo?
        // Remove espaços e caracteres especiais para checar palíndromos reais se necessário,
        // mas aqui faremos a checagem direta comparando as extremidades da string limpa.
        String limpa = sMinusculo.replaceAll("\\s+", ""); // remove espaços para validação ideal
        boolean ehPalindromo = true;
        int esquerda = 0;
        int direita = limpa.length() - 1;

        while (esquerda < direita) {
            if (limpa.charAt(esquerda) != limpa.charAt(direita)) {
                ehPalindromo = false;
                break;
            }
            esquerda++;
            direita--;
        }

        // Exibição dos resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("a) Número de caracteres: " + numCaracteres);
        System.out.println("b) Maiúsculo: " + maiusculo);
        System.out.println("c) Número de vogais: " + vogais);
        System.out.println("d) Começa com 'UNI'? " + (comecaUni ? "Sim" : "Não"));
        System.out.println("e) Termina com 'RIO'? " + (terminaRio ? "Sim" : "Não"));
        System.out.println("f) Número de dígitos (0-9): " + digitos);
        System.out.println("g) É um palíndromo? " + (ehPalindromo && !limpa.isEmpty() ? "Sim" : "Não"));

        input.close();
    }
}
