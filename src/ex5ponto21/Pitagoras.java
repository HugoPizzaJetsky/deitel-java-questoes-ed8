package ex5ponto21;

public class Pitagoras {

    public static void tabelaTriplosDePitagoras() {
        for (int i = 1; i < 500; i++) {
            for (int j = 1; j < 500; j++) {
                for (int k = 1; k < 500; k++) {
                    if (i * i + j * j == k * k) {
                        System.out.printf("%d %d %d formam trinagulo retangulo\n", i, j, k);
                    }
                }
            }
        }
    }
}
