package my.work.demo.inner.local;

public class Outer {

    private static final String o1 = "Outer static variable";

    private final String o2 = "Outer non static variable";

    private static void om1() {
        System.out.println("Inside outer static method");
    }

    private void om2() {
        System.out.println("Inside outer non static method");
    }

    private void om3() {
        class Inner {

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

        Inner.im1();

        Inner inner = new Inner();
        inner.im2();
    }

    static void main() {
        Outer outer = new Outer();
        outer.om3();
    }

}
