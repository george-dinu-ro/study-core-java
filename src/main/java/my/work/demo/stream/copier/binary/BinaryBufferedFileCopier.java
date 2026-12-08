package my.work.demo.stream.copier.binary;

import java.io.*;

public class BinaryBufferedFileCopier {

    private static final String PATH = "src/main/resources/";

    private static final String DESTINATION_FILE_NAME_PREFIX = "copied-";

    public static void copy(String sourceFileName) {
        try (var inputStream = new FileInputStream(PATH + sourceFileName);
             var bufferedInputStream = new BufferedInputStream(inputStream);
             var outputStream = new FileOutputStream(PATH + DESTINATION_FILE_NAME_PREFIX + sourceFileName);
             var bufferedOutputStream = new BufferedOutputStream(outputStream)) {

            int i;

            while ((i = bufferedInputStream.read()) != -1) {
                bufferedOutputStream.write(i);
            }

            System.out.println("Copied done");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        BinaryBufferedFileCopier.copy("image.jpg");
    }

}
