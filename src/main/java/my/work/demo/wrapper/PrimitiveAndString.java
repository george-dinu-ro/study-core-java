package my.work.demo.wrapper;

public class PrimitiveAndString {

    public static void main(String[] args) {
        PrimitiveAndString.conversionWithWrapper();
        PrimitiveAndString.conversionWithString();
    }

    private static void conversionWithWrapper() {
        System.out.println("Inside conversionWithWrapper");
        int i1 = 10;
        String s = Integer.toString(i1);
        int i2 = Integer.parseInt(s);

        System.out.println(i1);
        System.out.println(s);
        System.out.println(i2);
    }

    private static void conversionWithString() {
        System.out.println("Inside conversionWithString");
        int i1 = 10;
        String s = String.valueOf(i1);
        int i2 = Integer.parseInt(s);

        System.out.println(i1);
        System.out.println(s);
        System.out.println(i2);
    }

}
