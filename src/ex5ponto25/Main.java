package ex5ponto25;

public class Main {
    public static void main(String[] args) {

        for (int linha = 0; linha < 5; linha++) {
            for (int espaco = 4 - linha; espaco > 0; espaco--) {
                System.out.print(" ");
            }
            for (int caractere  = 1 + linha * 2; caractere > 0; caractere--) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int linha = 0; linha < 5; linha++) {
            for (int espaco = 1 + linha; espaco > 0; espaco--) {
                System.out.print(" ");
            }
            for (int caractere  = 7 - linha * 2; caractere > 0; caractere--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
