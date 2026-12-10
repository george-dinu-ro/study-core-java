package my.work.demo.lambda.predicate.methodreference;

import java.util.function.Consumer;

public class ConstructorReference {

    public ConstructorReference(String string) {
        System.out.println(string);
    }

    static void main() {
        Consumer<String> consumer = ConstructorReference::new;
        consumer.accept("Hello world!");
    }

}
