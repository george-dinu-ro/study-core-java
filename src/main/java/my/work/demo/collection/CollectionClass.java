package my.work.demo.collection;

import java.util.Collection;
import java.util.stream.IntStream;

public class CollectionClass {

    public static void populate(Collection<Integer> collection, Integer[] numbers) {
        IntStream
                .range(0, numbers.length)
                .forEach(i -> collection.add(numbers[i]));

        System.out.println("Elements of: " + collection.getClass().getSimpleName());
        System.out.println(collection);
        System.out.println();
    }

}
