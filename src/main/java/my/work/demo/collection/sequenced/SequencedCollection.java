package my.work.demo.collection.sequenced;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SequencedCollection {
    static void main() {
        sequencedList();
        sequencedSet();
    }

    private static void sequencedList() {
        System.out.println("\nsequencedList");
        var list = List.of(1, 2, 3, 4, 5);

        System.out.println("First element: " + list.getFirst());
        System.out.println("Last element: " + list.getLast());
        System.out.println("Original list: " + list);
        System.out.println("Reversed list: " + list.reversed());
    }

    private static void sequencedSet() {
        System.out.println("\nsequencedSet");
        var set = new LinkedHashSet(List.of("a", "b", "c", "d", "e"));

        System.out.println("First element: " + set.getFirst());
        System.out.println("Last element: " + set.getLast());
        System.out.println("Original list: " + set);
        System.out.println("Reversed list: " + set.reversed());
    }

}
