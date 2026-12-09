package my.work.demo.random;

import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class RandomClass {

    public static Integer[] getRandomArray(int size, int max) {
        var random = new Random();
        var array = new Integer[size];

        IntStream
                .range(0, size)
                .forEach(i -> array[i] = random.nextInt(max));

        return array;
    }

    static void main() {
        var integers = RandomClass.getRandomArray(10, 100);

        Stream
                .of(integers)
                .forEach(System.out::println);
    }

}
