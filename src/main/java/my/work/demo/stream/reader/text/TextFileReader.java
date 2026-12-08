package my.work.demo.stream.reader.text;

import java.io.FileReader;
import java.io.IOException;

public class TextFileReader {

    private static final String PATH = "src/main/resources/";

    public static void read(String fileName) {
        try (var reader = new FileReader(PATH + fileName)) {
            int i;

            while ((i = reader.read()) != -1) {
                System.out.print((char) i);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        TextFileReader.read("flat-text-file.txt");
    }
}
