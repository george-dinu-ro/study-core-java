package my.work.demo.stream.reader.binary;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class BinaryBufferedFileReader {

    private static final String PATH = "src/main/resources/";

    public static void read(String fileName) {
        try (var inputStream = new FileInputStream(BinaryBufferedFileReader.PATH + fileName);
             var buffer = new BufferedInputStream(inputStream)) {

            int i;

            while ((i = buffer.read()) != -1) {
                System.out.print((char) i);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        BinaryBufferedFileReader.read("flat-text-file.txt");
    }

}
