package my.work.demo.overloading;

public class ObjectTypePromotion {

    static void main() {
        var obj = new ObjectTypePromotion();
        obj.display("test");
        obj.display(new Object());
        obj.display(new Exception());
    }

    public void display(String s) {
        System.out.println("Inside String method: " + s);
    }

    public void display(Object o) {
        System.out.println("Inside Object method: " + o);
    }

}
