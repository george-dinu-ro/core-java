package my.work.demo.stream;

import java.util.List;

public class While {
    static void main() {
        var list = List.of(10, 20, 30, 40, 50, 10, 20, 30, 40, 50);

        takeWhile(list);
        dropWhile(list);
    }

    private static void takeWhile(List<Integer> list) {
        System.out.println("takeWhile");
        list
                .stream()
                .takeWhile(x -> x < 40)
                .forEach(System.out::println);
    }

    private static void dropWhile(List<Integer> list) {
        System.out.println("dropWhile");
        list
                .stream()
                .dropWhile(x -> x < 40)
                .forEach(System.out::println);
    }
}
