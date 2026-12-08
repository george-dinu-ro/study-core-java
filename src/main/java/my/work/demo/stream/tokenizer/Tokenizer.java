package my.work.demo.stream.tokenizer;

import java.util.StringTokenizer;

public class Tokenizer {

    public static void tokenize(String input) {
        showData(new StringTokenizer(input));
    }

    public static void tokenize(String input, String token) {
        showData(new StringTokenizer(input, token));
    }

    private static void showData(StringTokenizer tokenizer) {
        while (tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
        }
    }

    static void main() {
        Tokenizer.tokenize("Hello World");
        Tokenizer.tokenize("Hello,World", ",");
    }

}
