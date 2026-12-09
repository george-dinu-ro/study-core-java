package my.work.demo.collection.set;

import my.work.demo.collection.CollectionClass;
import my.work.demo.random.RandomClass;

import java.util.*;

public class SetImplementation {

    static void main() {
        var numbers = RandomClass.getRandomArray(10, 100);

        CollectionClass.populate(new HashSet<>(), numbers);
        CollectionClass.populate(new LinkedHashSet<>(), numbers);
        CollectionClass.populate(new TreeSet<>(), numbers);
    }

}
