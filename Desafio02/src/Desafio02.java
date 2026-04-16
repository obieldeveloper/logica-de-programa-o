
//2 - Faça um algoritmo para receber um número qualquer e imprimir na tela se o número é par ou ímpar, positivo ou negativo.

import java.util.Scanner;

class Desafio02 {
    static void main() {


        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um valor numerico: ");
        int A = scanner.nextInt();


        if (A % 2 == 0) {
            System.out.println(A + " é PAR.");
        } else {
            System.out.println(A + " é ÍMPAR.");
        }


        if ( A < 0 ) {
            System.out.println(" o numero eh negativo ");
        } else {
            System.out.println("o numero eh positivo ");
        }


    }
}