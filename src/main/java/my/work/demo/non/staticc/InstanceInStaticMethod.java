package my.work.demo.non.staticc;

public class InstanceInStaticMethod {

    private static InstanceInStaticMethod obj = new InstanceInStaticMethod();

    static {
        System.out.println("Inside static block");
        System.out.println(InstanceInStaticMethod.obj);
        InstanceInStaticMethod.init();
    }

    private static void init() {
        System.out.println("Inside static method");
        InstanceInStaticMethod.obj = new InstanceInStaticMethod();
    }

	static void main() {
		System.out.println("Inside main method");
		System.out.println(InstanceInStaticMethod.obj);
	}

}
