package my.work.demo.problem;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringCharactersCounter {

    private static Map<Character, Long> countUsingMap(String input) {
        Map<Character, Long> characterMap = new HashMap<>();

        for (char character : input.toCharArray()) {
            characterMap.merge(character, 1L, Long::sum);
        }

        return characterMap;
    }

    private static Map<Character, Long> countUsingStream(String input) {
        return input.chars()
                .mapToObj(i -> (char) i)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    static void main() {
        String input = "Hello From Earth!";
        Map<Character, Long> counts1 = countUsingMap(input);
        Map<Character, Long> counts2 = countUsingStream(input);

        System.out.println("Input: " + input);
        System.out.println("Counts1: " + counts1);
        System.out.println("Counts2: " + counts2);
    }

}
