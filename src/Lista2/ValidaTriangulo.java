package Lista2;

import java.util.Scanner;

public class ValidaTriangulo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Lado A: "); double a = input.nextDouble();
        System.out.print("Lado B: "); double b = input.nextDouble();
        System.out.print("Lado C: "); double c = input.nextDouble();

        // Verifica a propriedade de existência de um triângulo
        if (a < (b + c) && b < (a + c) && c < (a + b)) {
            if (a == b && b == c) {
                System.out.println("O triângulo é Equilátero.");
            } else if (a == b || a == c || b == c) {
                System.out.println("O triângulo é Isósceles.");
            } else {
                System.out.println("O triângulo é Escaleno.");
            }
        } else {
            System.out.println("Os lados fornecidos não caracterizam um triângulo.");
        }
        input.close();
    }
}