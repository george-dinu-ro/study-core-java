package my.work.demo.wrapper;

public class PrimitiveAndObject {

    public static void main(String[] args) {
        PrimitiveAndObject.explicitConversion();
        PrimitiveAndObject.implicitConversion();
    }

    private static void explicitConversion() {
        System.out.println("Inside explicit conversion");
        int i1 = 10;
        Integer j = Integer.valueOf(i1);
        int i2 = j.intValue();

        System.out.println(i1);
        System.out.println(j);
        System.out.println(i2);
    }

    private static void implicitConversion() {
        System.out.println("Inside implicit conversion");
        int i1 = 10;
        Integer j = i1;
        int i2 = j;

        System.out.println(i1);
        System.out.println(j);
        System.out.println(i2);
    }

}
