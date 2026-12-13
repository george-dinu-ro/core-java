package my.work.demo.stream;

import java.util.stream.Stream;

public class OfNullable {
    static void main() {
        Stream.of(10, 20, 30, null, 40, 50)
                .flatMap(Stream::ofNullable)
                .forEach(System.out::println);
    }
}
