package my.work.demo.non.staticc;

public class NonStaticMethod {

    {
        System.out.println("Inside non static block");
        this.method();
    }

    public NonStaticMethod() {
        System.out.println("Inside constructor");
        this.method();
    }

    private void method() {
        System.out.println("Inside non static method");
    }

	static void main() {
		System.out.println("Inside main method");
		NonStaticMethod obj = new NonStaticMethod();
		System.out.println("Inside main method");
		obj.method();
	}

}
