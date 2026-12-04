package my.work.demo.non.staticc;

public class NonStaticBlock {

    {
        System.out.println("Inside first non static block");
    }

    {
        System.out.println("Inside second non static block");
    }

    public NonStaticBlock() {
        System.out.println("Inside constructor");
    }

	static void main() {
		System.out.println("Inside main method");
		new NonStaticBlock();
	}

}
