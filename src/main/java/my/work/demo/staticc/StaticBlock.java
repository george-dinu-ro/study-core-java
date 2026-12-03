package my.work.demo.staticc;

public class StaticBlock {

    static {
        System.out.println("Inside first static block");
    }

    static {
        System.out.println("Inside second static block");
    }

    public static void main(String[] args) {
        System.out.println("Inside main method");
    }

}
