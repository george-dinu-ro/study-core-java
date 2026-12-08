package my.work.demo.stream.copier.binary;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BinaryFileCopier {

    private static final String PATH = "src/main/resources/";

    private static final String DESTINATION_FILE_NAME_PREFIX = "copied-";

    public static void copy(String sourceFileName) {
        try (var inputStream = new FileInputStream(PATH + sourceFileName);
             var outputStream = new FileOutputStream(PATH + DESTINATION_FILE_NAME_PREFIX + sourceFileName)) {

            int i;

            while ((i = inputStream.read()) != -1) {
                outputStream.write(i);
            }

            System.out.println("Copied done");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        BinaryFileCopier.copy("image.jpg");
    }

}
