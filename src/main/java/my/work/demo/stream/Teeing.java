package my.work.demo.stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Teeing {

    private record Result(Long count, List<Integer> list) {
    }

    static void main() {
        var result = Stream
                .of(10, 20, 30, 40, 50, 60, 70, 80, 90)
                .collect(
                        Collectors.teeing(
                                Collectors.counting(),
                                Collectors.filtering(i -> i > 40, Collectors.toList()),
                                Result::new));

        System.out.println(result);
    }

}
