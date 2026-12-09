package my.work.demo.collection.list;

import my.work.demo.collection.CollectionClass;
import my.work.demo.random.RandomClass;

import java.util.*;

public class ListImplementation {

    static void main() {
        var numbers = RandomClass.getRandomArray(10, 100);

        CollectionClass.populate(new ArrayList<>(), numbers);
        CollectionClass.populate(new LinkedList<>(), numbers);
        CollectionClass.populate(new Vector<>(), numbers);
    }

}
