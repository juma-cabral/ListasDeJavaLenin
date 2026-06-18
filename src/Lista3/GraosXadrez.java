package Lista3;

import java.math.BigInteger;

public class GraosXadrez {
    public static void main(String[] args) {
        BigInteger totalGraos = BigInteger.ZERO;
        BigInteger graosNaCasa = BigInteger.ONE; // Primeira casa tem 1 grão

        for (int casa = 1; casa <= 64; casa++) {
            totalGraos = totalGraos.add(graosNaCasa);
            graosNaCasa = graosNaCasa.multiply(BigInteger.valueOf(2)); // Dobra para a próxima casa
        }

        System.out.println("O número total de grãos que o monge esperava receber é:");
        System.out.println(totalGraos);
    }
}