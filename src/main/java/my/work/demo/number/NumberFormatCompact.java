package my.work.demo.number;

import java.text.NumberFormat;
import java.util.Locale;

public class NumberFormatCompact {
    static void main() {
        defaultFormat();
        customFormat();
    }

    private static void defaultFormat() {
        NumberFormat fmt = NumberFormat.getCompactNumberInstance();
        System.out.println(fmt.format(1_000));
    }

    private static void customFormat() {
        NumberFormat fmt = NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.LONG);
        System.out.println(fmt.format(1_000));
    }

}
