package my.work.demo.non.staticc;

public class NonStaticVariable {

    private String variable;

    {
        System.out.println("Inside non static block");
        System.out.println("Print variable: " + this.variable);
    }

    public NonStaticVariable(String variable) {
        this.variable = variable;
        System.out.println("Inside constructor");
        System.out.println("Print variable: " + this.variable);
    }

    private void method() {
        System.out.println("Inside non static method");
        System.out.println("Print variable: " + this.variable);
    }

    public static void main(String[] args) {
        System.out.println("Inside main method");
        NonStaticVariable obj = new NonStaticVariable("non statis variable");
        System.out.println("Inside main method");
        System.out.println("Print variable: " + obj.variable);
        obj.method();
    }

}
