package my.work.demo.collection.immutable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ImmutableList {

    static void main() {
        immutable1();
        immutable2();
        immutable3();
        immutable4();
    }

    private static void immutable1() {
        System.out.println("\nimmutable1");
        List<String> immutable = Arrays.asList("a", "b", "c");

        try {
            immutable.add("d");

        } catch (RuntimeException e) {
            System.out.println(e.getClass());
        }
    }

    private static void immutable2() {
        System.out.println("\nimmutable2");
        List<String> immutable = List.of("a", "b", "c");

        try {
            immutable.add("d");

        } catch (RuntimeException e) {
            System.out.println(e.getClass());
        }
    }

    private static void immutable3() {
        System.out.println("\nimmutable3");
        List<String> mutable = new ArrayList<>(List.of("a", "b", "c"));
        List<String> view = Collections.unmodifiableList(mutable);

        System.out.println("\nBefore add element");
        System.out.println("Mutable: " + mutable);
        System.out.println("View: " + view);

        mutable.add("d");
        System.out.println("\nAfter add element");
        System.out.println("Mutable: " + mutable);
        System.out.println("View: " + view);

        try {
            view.add("e");

        } catch (RuntimeException e) {
            System.out.println(e.getClass());
        }
    }

    private static void immutable4() {
        System.out.println("\nimmutable4");
        List<String> mutable = new ArrayList<>(List.of("a", "b", "c"));
        List<String> immutable = List.copyOf(mutable);

        System.out.println("\nBefore add element");
        System.out.println("Mutable: " + mutable);
        System.out.println("Immutable: " + immutable);

        mutable.add("d");
        System.out.println("\nAfter add element");
        System.out.println("Mutable: " + mutable);
        System.out.println("Immutable: " + immutable);

        try {
            immutable.add("e");

        } catch (RuntimeException e) {
            System.out.println(e.getClass());
        }
    }

}
