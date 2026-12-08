package my.work.demo.stream.copier.text;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TextFileCopier {

    private static final String PATH = "src/main/resources/";

    private static final String DESTINATION_FILE_NAME_PREFIX = "copied-";

    public static void copy(String sourceFileName) {
        try (var reader = new FileReader(PATH + sourceFileName);
             var writer = new FileWriter(PATH + DESTINATION_FILE_NAME_PREFIX + sourceFileName)) {

            int i;

            while ((i = reader.read()) != -1) {
                writer.write(i);
            }

            System.out.println("Copied done");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        TextFileCopier.copy("complex-text-file.txt");
    }


}
