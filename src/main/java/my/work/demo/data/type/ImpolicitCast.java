package my.work.demo.data.type;

public class ImpolicitCast {
	public static void main(String[] args) {
		byte b = 100;
		int i = b;
		System.out.println(i);

		char ch = 'a';
		int a = ch;
		System.out.println(a);
	}
}
