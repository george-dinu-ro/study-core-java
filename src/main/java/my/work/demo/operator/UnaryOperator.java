package my.work.demo.operator;

public class UnaryOperator {

    static void main() {
        int i = 10;

        UnaryOperator.preIncrement(i);
        UnaryOperator.postIncrement(i);
        UnaryOperator.preDecrement(i);
        UnaryOperator.postDecrement(i);
    }

    private static void preIncrement(int i) {
        System.out.println("Inside preIncrement");
        int j = ++i;

        System.out.println("i: " + i);
        System.out.println("j: " + j);
    }

    private static void postIncrement(int i) {
        System.out.println("Inside postIncrement");
        int j = i++;

        System.out.println("i: " + i);
        System.out.println("j: " + j);
    }

    private static void preDecrement(int i) {
        System.out.println("Inside preDecrement");
        int j = --i;

        System.out.println("i: " + i);
        System.out.println("j: " + j);
    }

    private static void postDecrement(int i) {
        System.out.println("Inside postDecrement");
        int j = i--;

        System.out.println("i: " + i);
        System.out.println("j: " + j);
    }

}
