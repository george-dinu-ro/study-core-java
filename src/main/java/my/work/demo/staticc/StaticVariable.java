package my.work.demo.staticc;

public class StaticVariable {

    private static String variable = "static variable";

    static {
        System.out.println("Inside static block");
        System.out.println("Print variable: " + StaticVariable.variable);
    }

    private static void method() {
        System.out.println("Inside static method");
        System.out.println("Print variable: " + StaticVariable.variable);
    }

	static void main() {
		System.out.println("Inside main method");
		System.out.println("Print variable: " + StaticVariable.variable);
		StaticVariable.method();
	}

}
