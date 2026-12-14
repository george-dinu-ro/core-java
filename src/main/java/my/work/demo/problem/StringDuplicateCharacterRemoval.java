package my.work.demo.problem;

import java.util.stream.Collectors;

public class StringDuplicateCharacterRemoval {

    private static String removeDuplicates(String input) {
        return input.chars()
                .distinct()
                .mapToObj(Character::toString)
                .collect(Collectors.joining());
    }

    static void main() {
        String input = "aaaaaaaaaaaaaabbbcccccccccccdddddefffggghhhoiii";
        String output = removeDuplicates(input);

        System.out.println("Original: " + input);
        System.out.println("Modified: " + output);
    }

}
