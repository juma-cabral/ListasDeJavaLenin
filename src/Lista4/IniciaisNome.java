package Lista4;

import java.util.Scanner;

public class IniciaisNome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o nome completo: ");
        String nomeCompleto = input.nextLine();


        String[] partes = nomeCompleto.split("\\s+");
        StringBuilder iniciais = new StringBuilder();


        String conectores = " e do da dos das de di du ";

        for (String parte : partes) {
            if (!parte.isEmpty()) {

                String parteMin_espaco = " " + parte.toLowerCase() + " ";

                if (!conectores.contains(parteMin_espaco)) {

                    iniciais.append(Character.toUpperCase(parte.charAt(0)));
                }
            }
        }

        System.out.println("Iniciais: " + iniciais.toString());
        input.close();
    }
}
