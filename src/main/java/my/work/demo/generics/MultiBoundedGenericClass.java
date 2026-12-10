package my.work.demo.generics;

public class MultiBoundedGenericClass<T extends Thread & Comparable<String>> {

    private final T t;

    public MultiBoundedGenericClass(T t) {
        this.t = t;
    }

    public T getT() {
        return t;
    }

    static class MultiBounded extends Thread implements Comparable<String> {

        @Override
        public int compareTo(String o) {
            return 0;
        }

    }

    static void main() {
        var generic = new MultiBoundedGenericClass<>(new MultiBounded());
        System.out.println(generic);
        System.out.println(generic.getT());
    }

}




