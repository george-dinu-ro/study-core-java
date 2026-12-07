package my.work.demo.inner.nonstatic;

public class Outer {

    private static final String o1 = "Outer static variable";

    private final String o2 = "Outer non static variable";

    private static void om1() {
        System.out.println("Inside outer static method");
    }

    private void om2() {
        System.out.println("Inside outer non static method");
    }

    private class Inner {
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
            System.out.println("Outer variable: " + Outer.this.o2);
            System.out.print("Outer method: ");
            Outer.this.om2();
        }
    }

    static void main() {
        Outer outer = new Outer();
        Inner inner = outer.new Inner();

        showOuter(outer);
        showInner(inner);
    }

    private static void showOuter(Outer outer) {
        System.out.println(Outer.o1);
        Outer.om1();

        System.out.println(outer.o2);
        outer.om2();
    }

    private static void showInner(Inner inner) {
        System.out.println(Inner.i1);
        Inner.im1();

        System.out.println(inner.i2);
        inner.im2();
    }

}
