package my.work.demo.lambda.predicate;

import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PredicateOperations {

    private static final Predicate<Integer> IS_GREATER_THAN_FIVE = i -> i > 5;

    static void main() {
        var arr = new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9};

        showNumbers(arr);
        directOperation(arr);
        negateOperation(arr);
        andPredicate(arr);
        orPredicate(arr);
    }

    private static void showNumbers(Integer[] arr) {
        System.out.println("Numbers");
        operation(Objects::nonNull, arr);
    }

    private static void directOperation(Integer[] integers) {
        System.out.println("Greater than 5");
        operation(IS_GREATER_THAN_FIVE, integers);
    }

    private static void negateOperation(Integer[] arr) {
        System.out.println("Lower than or equals 5");
        operation(IS_GREATER_THAN_FIVE.negate(), arr);
    }

    private static void andPredicate(Integer[] arr) {
        System.out.println("Greater than 5 and even");
        operation(IS_GREATER_THAN_FIVE.and(PredicateInterface.IS_EVEN), arr);
    }

    private static void orPredicate(Integer[] arr) {
        System.out.println("Greater than 5 or even");
        operation(IS_GREATER_THAN_FIVE.or(PredicateInterface.IS_EVEN), arr);
    }

    private static void operation(Predicate<Integer> predicate, Integer[] integers) {
        var string = Stream.of(integers)
                .filter(predicate)
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        System.out.println(string);
        System.out.println();
    }

}
