package my.work.demo.non.staticc;

public class ThisKeyword {

    public ThisKeyword() {
        System.out.println(this);
    }

	static void main() {
		new ThisKeyword();
		new ThisKeyword();
	}

}
