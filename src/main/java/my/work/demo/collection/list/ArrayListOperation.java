package my.work.demo.collection.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListOperation {

    static void main() {
        reshuffleElements();
        updateElement();
        addList();
        removeElementByIndex();
        removeElementByValue();
    }

    private static void reshuffleElements() {
        var list = getList();
        System.out.println("Before shifting");
        System.out.println(list);

        list.add(1, "x");
        System.out.println("After shifting");
        System.out.println(list);
    }

    private static void updateElement() {
        var list = getList();
        System.out.println("Before updating");
        System.out.println(list);

        list.set(1, "x");
        System.out.println("After updating");
        System.out.println(list);
    }

    private static void addList() {
        var list = getList();
        System.out.println("Before adding");
        System.out.println(list);

        list.addAll(1, List.of("x", "y", "z"));
        System.out.println("After adding");
        System.out.println(list);
    }

    private static void removeElementByIndex() {
        var list = getList();
        System.out.println("Before removing");
        System.out.println(list);

        list.remove(1);
        System.out.println("After removing");
        System.out.println(list);
    }

    private static void removeElementByValue() {
        var list = getList();
        System.out.println("Before removing");
        System.out.println(list);

        list.remove("b");
        System.out.println("After removing");
        System.out.println(list);
    }

    private static List<String> getList() {
        return new ArrayList<>(List.of("a", "b", "c"));
    }

}
