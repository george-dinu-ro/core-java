package my.work.demo.problem;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringWordsReverse {

    private static String reverse(String input) {
        return Stream
                .of(input.split(" "))
                .map(s -> new StringBuilder(s).reverse().toString())
                .collect(Collectors.joining(" "));
    }

    static void main() {
        String input = "Hello From Earth!";
        String reversed = reverse(input);

        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversed);
    }

}
