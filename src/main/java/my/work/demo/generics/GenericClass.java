package my.work.demo.generics;

public class GenericClass<T> {

    private final T t;

    public GenericClass(T t) {
        this.t = t;
    }

    public Class<?> getType() {
        return t.getClass();
    }

    public T getT() {
        return t;
    }

    static void main() {
        var genericString = new GenericClass<>("hello");
        System.out.println(genericString.getType());
        System.out.println(genericString.getT());
        System.out.println();

        var genericInteger = new GenericClass<>(10);
        System.out.println(genericInteger.getType());
        System.out.println(genericInteger.getT());
    }

}
