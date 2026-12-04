package my.work.demo.overloading;

public class PrimitiveTypePromotion {

    static void main() {
        var obj = new PrimitiveTypePromotion();

        obj.display(10);
        obj.display(10.3F);
        obj.display(11L);
    }

    public void display(int i) {
        System.out.println("Inside integer method: " + i);
    }

    public void display(float f) {
        System.out.println("Inside float method: " + f);
    }

}
