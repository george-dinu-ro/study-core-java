package my.work.demo.non.staticc;

public class InitializationBlock {

    static {
        System.out.println("Inside static block");
    }

    {
        System.out.println("Inside non static block");
    }

    public InitializationBlock() {
        System.out.println("Inside constructor");
    }

	static void main() {
		System.out.println("Inside main method");
		new InitializationBlock();
		new InitializationBlock();
		new InitializationBlock();
	}

}
