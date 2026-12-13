package my.work.demo.string;

public class Transform {
    static void main() {
        String input = "hello";
        String output = input.transform(String::toUpperCase);
        System.out.println(output);
    }
}
