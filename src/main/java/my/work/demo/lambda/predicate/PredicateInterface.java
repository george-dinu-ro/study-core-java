package my.work.demo.lambda.predicate;

import java.util.function.Predicate;
import java.util.stream.Stream;

public class PredicateInterface {

    static final Predicate<Integer> IS_EVEN = i -> i % 2 == 0;

    static void main() {
        test();
        filter();
    }

    private static void test() {
        var number1 = 2;
        var number2 = 3;

        System.out.println(number1 + " : " + IS_EVEN.test(number1));
        System.out.println(number2 + " : " + IS_EVEN.test(number2));
    }

    private static void filter() {
        var numbers = new Integer[]{1, 2, 3, 4, 5};

        Stream
                .of(numbers)
                .filter(IS_EVEN)
                .forEach(System.out::println);
    }

}
