package my.work.demo.generics;

import java.util.ArrayList;
import java.util.List;

public class WildcardGenericMethod {

    public void wildcard(List<?> list) {
        list.add(null);
        System.out.println("Wildcard: " + list);

        String firstElement = (String) list.getFirst();
        System.out.println("First element: " + firstElement);
        System.out.println();
    }

    public void wildcardUpperBound(List<? extends String> list) {
        list.add(null);
        System.out.println("Upper bound wildcard: " + list);

        String firstElement = list.getFirst();
        System.out.println("First element: " + firstElement);
        System.out.println();
    }

    public void wildcardLowerBound(List<? super String> list) {
        list.add("d");
        System.out.println("Lower bound wildcard: " + list);

        String firstElement = (String) list.getFirst();
        System.out.println("First element: " + firstElement);
        System.out.println();
    }

    static void main() {
        var generic = new WildcardGenericMethod();
        generic.wildcard(new ArrayList<>(List.of("a", "b", "c")));
        generic.wildcardUpperBound(new ArrayList<>(List.of("a", "b", "c")));
        generic.wildcardLowerBound(new ArrayList<>(List.of("a", "b", "c")));
    }

}
