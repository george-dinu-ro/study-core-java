package my.work.demo.wrapper;

public class ObjectAndString {

    public static void main(String[] args) {
        ObjectAndString.conversionWithWrapperV1();
        ObjectAndString.conversionWithWrapperV2();
        ObjectAndString.conversionWithString();
    }

    private static void conversionWithWrapperV1() {
        System.out.println("Inside conversionWithWrapperV1");
        int i1 = 10;
        String s = Integer.valueOf(i1).toString();
        int i2 = Integer.valueOf(s);

        System.out.println(i1);
        System.out.println(s);
        System.out.println(i2);
    }

    private static void conversionWithWrapperV2() {
        System.out.println("Inside conversionWithWrapperV2");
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
