package my.work.demo.inner.staticc;

public class Outer {

    private static final String o1 = "Outer static variable";

    private final String o2 = "Outer non static variable";

    private static void om1() {
        System.out.println("Inside outer static method");
    }

    private void om2() {
        System.out.println("Inside outer non static method");
    }

    private static class Inner {
        private static final String i1 = "Inner static variable";

        private final String i2 = "Inner non static variable";

        private static void im1() {
            System.out.println("Inside inner static method");
            System.out.println("Outer static variable: " + Outer.o1);
            System.out.print("Outer static method: ");
            Outer.om1();
        }

        private void im2() {
            System.out.println("Inside inner non static method");
        }
    }

    static void main() {
        showOuter();
        showInner();
    }

    private static void showOuter() {
        Outer outer = new Outer();

        System.out.println(Outer.o1);
        Outer.om1();

        System.out.println(outer.o2);
        outer.om2();
    }

    private static void showInner() {
        Outer.Inner inner = new Outer.Inner();

        System.out.println(Inner.i1);
        Inner.im1();

        System.out.println(inner.i2);
        inner.im2();
    }

}
