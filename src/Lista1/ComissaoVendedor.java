package Lista1;

import java.util.Scanner;

public class ComissaoVendedor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Identificação do vendedor: ");
        String idVendedor = input.nextLine();

        System.out.print("Código da peça: ");
        String codigoPeca = input.nextLine();

        System.out.print("Preço unitário da peça: R$ ");
        double precoUnitario = input.nextDouble();

        System.out.print("Quantidade vendida: ");
        int quantidade = input.nextInt();

        double totalVenda = precoUnitario * quantidade;
        double comissao = totalVenda * 0.05;


        System.out.println("Vendedor: " + idVendedor);
        System.out.println("Peça: " + codigoPeca);
        System.out.printf("Total da Venda: R$ %.2f\n", totalVenda);
        System.out.printf("Comissão (5%%): R$ %.2f\n", comissao);

        input.close();
    }
}
