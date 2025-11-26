import java.io.IOException;
import java.io.RandomAccessFile;

public class RandomAccessReader {

    public static void readFromPosition(String fileName, long position) {
        try (RandomAccessFile raf = new RandomAccessFile(fileName, "r")) {
            if (position < 0 || position >= raf.length()) {
                System.out.println("Position out of range. File size: " + raf.length());
                return;
            }
            raf.seek(position);
            String line = raf.readLine(); // reads one line starting at that position
            System.out.println("Data from position " + position + ":");
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("Error using RandomAccessFile: " + e.getMessage());
        }
    }
}
