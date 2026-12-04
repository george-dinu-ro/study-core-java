package my.work.demo.overriding;

public class Bootstrap {

    static void main() {
        Bootstrap.staticParentCall();
        Bootstrap.staticChildCall();
        Bootstrap.parentCall();
        Bootstrap.childCall();
        Bootstrap.polymorphicCall();
    }

    private static void staticParentCall() {
        System.out.println(Parent.publicStaticProperty);
        Parent.showPrivateStaticProperty();
        Parent.showPublicStaticProperty();
    }

    private static void staticChildCall() {
        System.out.println(Child.publicStaticProperty);
        Child.showPrivateStaticProperty();
        Child.showPublicStaticProperty();
    }

    private static void parentCall() {
        Parent obj = new Parent();
        System.out.println(obj.publicProperty);
        obj.showPrivateProperty();
        obj.showPublicProperty();
    }

    private static void childCall() {
        Child obj = new Child();
        System.out.println(obj.publicProperty);
        obj.showPrivateProperty();
        obj.showPublicProperty();
    }

    private static void polymorphicCall() {
        Parent obj = new Child();
        System.out.println(obj.publicProperty);
        obj.showPrivateProperty();
        obj.showPublicProperty();
    }

}
