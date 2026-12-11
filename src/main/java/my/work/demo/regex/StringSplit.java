package my.work.demo.regex;

import java.util.Arrays;
import java.util.regex.Pattern;

public class StringSplit {

    // same as [.]
    private static final String PATTERN = "\\.";

    static void main() {
        System.out.println(Arrays.toString(splitV1("how.are.you")));
        System.out.println(Arrays.toString(splitV2("how.are.you")));
    }

    private static String[] splitV1(String string) {
        Pattern pattern = Pattern.compile(StringSplit.PATTERN);
        return pattern.split(string);
    }

    private static String[] splitV2(String string) {
        return string.split(StringSplit.PATTERN);
    }

}
