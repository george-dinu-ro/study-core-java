package my.work.demo.staticc;

public class StaticMethod {

    static {
        System.out.println("Inside static block");
        StaticMethod.method();
    }

    private static void method() {
        System.out.println("Inside static method");
    }

	static void main() {
		System.out.println("Inside main method");
		StaticMethod.method();
	}

}
