package my.work.demo.wrapper;

public class Constructor {

    public static void main(String[] args) {
        Constructor.fromPrimitive();
        Constructor.fromString();
    }

    private static void fromPrimitive() {
        System.out.println("Inside fromPrimitive");
        int i = 10;
        Integer j = new Integer(i);

        System.out.println(i);
        System.out.println(j);
    }

    private static void fromString() {
        System.out.println("Inside fromString");
        String s = "10";
        Integer j = new Integer(s);

        System.out.println(s);
        System.out.println(j);
    }

}
