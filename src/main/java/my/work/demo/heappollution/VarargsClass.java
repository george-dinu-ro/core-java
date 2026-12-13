package my.work.demo.heappollution;

import java.util.List;

public class VarargsClass {
    static void main() {
        VarargsClass.heapPollution(List.of("a"), List.of("b"));
        VarargsClass.methodWithoutAnnatoation(List.of("a"), List.of("b"));
        VarargsClass.methodWithAnnotation(List.of("a"), List.of("b"));
    }

    private static void heapPollution(List<String>... list) {
        Object[] objects = list;
        objects[0] = List.of(1);

        try {
            System.out.println(list[0].get(0));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void methodWithoutAnnatoation(List<String>... list) {
        List<String>[] objects = list;
        objects[0] = List.of("1");

        System.out.println(list[0].get(0));
    }

    @SafeVarargs
    private static void methodWithAnnotation(List<String>... list) {
        List<String>[] objects = list;
        objects[0] = List.of("1");

        System.out.println(list[0].get(0));
    }

}
