package my.work.demo.stream.reader.text;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TextBufferedFileReader {

    private static final String PATH = "src/main/resources/";

    public static void read(String fileName) {
        try (var reader = new FileReader(PATH + fileName);
             var buffer = new BufferedReader(reader)) {

            String line;

            while ((line = buffer.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        TextBufferedFileReader.read("flat-text-file.txt");
    }

}
