package hust.soict.computerscience.garbage;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class GarbageCreator {
    public static void main(String[] args) {
        try {
            byte[] inputBytes =
                    Files.readAllBytes(Paths.get("test.txt"));

            String outputString = "";

            long startTime = System.currentTimeMillis();

            for (byte b : inputBytes) {
                outputString += (char) b;
            }

            long endTime = System.currentTimeMillis();

            System.out.println("Time: " +
                    (endTime - startTime) + " ms");

            System.out.println("Length: " +
                    outputString.length());

        } catch (IOException e) {
            System.out.println("Cannot read file");
        }
    }
}

