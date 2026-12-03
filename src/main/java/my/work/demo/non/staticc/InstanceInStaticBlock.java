package my.work.demo.non.staticc;

public class InstanceInStaticBlock {

	private static InstanceInStaticBlock obj;

	static {
		System.out.println(InstanceInStaticBlock.obj);
		InstanceInStaticBlock.obj = new InstanceInStaticBlock();
	}

	public static void main(String[] args) {
		System.out.println(InstanceInStaticBlock.obj);
	}

}
