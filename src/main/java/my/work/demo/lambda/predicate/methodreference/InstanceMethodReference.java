package my.work.demo.lambda.predicate.methodreference;

import java.util.function.Function;

public class InstanceMethodReference {

    private String toUppercase(String s) {
        return s.toUpperCase();
    }

    static void main() {
        var instance = new InstanceMethodReference();
        Function<String, String> toUppercaseFunction = instance::toUppercase;
        System.out.println(toUppercaseFunction.apply("hello world!"));
    }

}
