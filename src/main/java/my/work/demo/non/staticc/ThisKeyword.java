package my.work.demo.non.staticc;

public class ThisKeyword {

	public ThisKeyword() {
		System.out.println(this);
	}

	public static void main() {
		new ThisKeyword();
		new ThisKeyword();
	}

}
