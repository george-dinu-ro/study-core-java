package my.work.demo.generics;

public class GenericMethod {

    public <T> T getT(T t) {
        return t;
    }

    static void main() {
        var generic = new GenericMethod();
        System.out.println(generic.getT("hello"));
    }

}
