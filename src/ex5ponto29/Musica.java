package ex5ponto29;

public class Musica {

    public static void tocar() {
        for (int dia = 1; dia <= 12; dia++) {

            System.out.print("On the ");
            switch (dia) {
                case 1:
                    System.out.println("first");
                    break;
                case 2:
                    System.out.println("second");
                    break;
                case 3:
                    System.out.println("third");
                    break;
                case 4:
                    System.out.println("fourth");
                    break;
                case 5:
                    System.out.println("fifth");
                    break;
                case 6:
                    System.out.println("sixth");
                    break;
                case 7:
                    System.out.println("seventh");
                    break;
                case 8:
                    System.out.println("eighth");
                    break;
                case 9:
                    System.out.println("ninth");
                    break;
                case 10:
                    System.out.println("tenth");
                    break;
                case 11:
                    System.out.println("eleventh");
                    break;
                case 12:
                    System.out.println("twelfth");
                    break;
            }

            switch (dia) {
                case 12: System.out.println("Twelve drummers drumming,");
                case 11: System.out.println("Eleven pipers piping,");
                case 10: System.out.println("Ten lords a-leaping,");
                case 9:  System.out.println("Nine ladies dancing,");
                case 8:  System.out.println("Eight maids a-milking,");
                case 7:  System.out.println("Seven swans a-swimming,");
                case 6:  System.out.print("Six geese a-laying,");
                case 5:  System.out.println("Five golden rings,");
                case 4:  System.out.println("Four calling birds,");
                case 3:  System.out.println("Three French hens,");
                case 2:  System.out.println("Two turtle doves, and");
                case 1:  System.out.println("A partridge in a pear tree.");
                    break;
            }
            System.out.println();
        }
    }
}
