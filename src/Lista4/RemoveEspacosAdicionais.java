package Lista4;

import java.util.Scanner;

public class RemoveEspacosAdicionais {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um texto com espaços adicionais: ");
        String texto = input.nextLine();


        String textoLimpo = texto.trim().replaceAll("\\s+", " ");

        System.out.println("Texto corrigido:");
        System.out.println(textoLimpo);

        input.close();
    }
}
