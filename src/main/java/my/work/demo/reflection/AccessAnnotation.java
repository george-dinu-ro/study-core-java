package my.work.demo.reflection;

public class AccessAnnotation {
    static void main() {
        MyAnnotation myAnnotation = Person.class.getAnnotation(MyAnnotation.class);
        System.out.println(myAnnotation.name());
        System.out.println(myAnnotation.age());
    }
}
