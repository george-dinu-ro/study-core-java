package my.work.demo.regex;

import java.util.regex.Pattern;

public class CharactersAndQuantifiers {
    static void main() {
        System.out.println(Pattern.matches("[abc]", "b"));
        System.out.println(Pattern.matches("\\d", "1"));
        System.out.println(Pattern.matches("\\D", "c"));
        System.out.println(Pattern.matches("[a-zA-Z0-9]{6}", "hello1"));
    }
}
