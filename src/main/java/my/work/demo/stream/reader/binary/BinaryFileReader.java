package my.work.demo.stream.reader.binary;

import java.io.FileInputStream;
import java.io.IOException;

public class BinaryFileReader {

    private static final String PATH = "src/main/resources/";

    public static void read(String fileName) {
        try (var inputStream = new FileInputStream(BinaryFileReader.PATH + fileName)) {
            int i;

            while ((i = inputStream.read()) != -1) {
                System.out.print((char) i);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        BinaryFileReader.read("flat-text-file.txt");
    }

}
