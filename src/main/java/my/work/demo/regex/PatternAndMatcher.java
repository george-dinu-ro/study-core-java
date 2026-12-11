package my.work.demo.regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternAndMatcher {
    static void main() {
        Pattern pattern = Pattern.compile("abc");
        Matcher matcher = pattern.matcher("abcdefghiabcdefghiabcdefghi");

        while (matcher.find()) {
            System.out.printf("(%s) - [%d:%d)\n", matcher.group(), matcher.start(), matcher.end());
        }
    }
}
