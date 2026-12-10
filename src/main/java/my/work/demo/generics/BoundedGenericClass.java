package my.work.demo.generics;

public class BoundedGenericClass<T extends Runnable> {

    private final T t;

    public BoundedGenericClass(T t) {
        this.t = t;
    }

    public T getT() {
        return t;
    }

    static void main() {
        var generic = new BoundedGenericClass<>(new Thread());
        System.out.println(generic);
        System.out.println(generic.getT());
    }

}
