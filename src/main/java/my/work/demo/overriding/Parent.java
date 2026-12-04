package my.work.demo.overriding;

public class Parent {

    private static String privateStaticProperty = "Parent private static property";

    public static String publicStaticProperty = "Parent public static property";

    private String privateProperty = "Parent private property";

    public String publicProperty = "Parent public property";

    public static void showPrivateStaticProperty() {
        System.out.println("Inside parent showPrivateStaticProperty");
        System.out.println(Parent.privateStaticProperty);
    }

    public static void showPublicStaticProperty() {
        System.out.println("Inside parent showPublicStaticProperty");
        System.out.println(Parent.publicStaticProperty);
    }

    public void showPrivateProperty() {
        System.out.println("Inside parent showPrivateProperty");
        System.out.println(this.privateProperty);
    }

    public void showPublicProperty() {
        System.out.println("Inside parent showPublicProperty");
        System.out.println(this.publicProperty);
    }

}
