package my.work.demo.overriding;

public class Child extends Parent {

    private static String privateStaticProperty = "Child private static property";

    public static String publicStaticProperty = "Child public static property";

    private String privateProperty = "Child private property";

    public String publicProperty = "Child public property";

    public static void showPrivateStaticProperty() {
        System.out.println("Inside child showPrivateStaticProperty");
        System.out.println(Child.privateStaticProperty);
    }

    public static void showPublicStaticProperty() {
        System.out.println("Inside child showPublicStaticProperty");
        System.out.println(Child.publicStaticProperty);
    }

    public void showPrivateProperty() {
        System.out.println("Inside child showPrivateProperty");
        System.out.println(this.privateProperty);
    }

    public void showPublicProperty() {
        System.out.println("Inside child showPublicProperty");
        System.out.println(this.publicProperty);
    }

}
