package my.work.demo.non.staticc;

public class DefaultConstructor {

	static {
		System.out.println("Inside static block");
	}

	{
		System.out.println("Inside non static block");
	}

	public static void main(String[] args) {
		System.out.println("Inside main method");
		new DefaultConstructor();
		new DefaultConstructor();
		new DefaultConstructor();
	}

}
