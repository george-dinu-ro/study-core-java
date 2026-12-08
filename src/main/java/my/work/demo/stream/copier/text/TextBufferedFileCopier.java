package my.work.demo.stream.copier.text;

import java.io.*;

public class TextBufferedFileCopier {

    private static final String PATH = "src/main/resources/";

    private static final String DESTINATION_FILE_NAME_PREFIX = "copied-";

    public static void copy(String sourceFileName) {
        try (var reader = new FileReader(PATH + sourceFileName);
             var writer = new FileWriter(PATH + DESTINATION_FILE_NAME_PREFIX + sourceFileName);
             var bufferedReader = new BufferedReader(reader);
             var bufferedWriter = new BufferedWriter(writer)) {

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }

            System.out.println("Copied done");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        TextBufferedFileCopier.copy("flat-text-file.txt");
    }

}
