import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileUtility {

    public static void printFileAttributes(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("File \"" + fileName + "\" does not exist.");
            return;
        }

        System.out.println("---- File Attributes ----");
        System.out.println("Absolute Path : " + file.getAbsolutePath());
        System.out.println("Size (bytes)  : " + file.length());
        System.out.println("Readable      : " + file.canRead());
        System.out.println("Writable      : " + file.canWrite());
        System.out.println("Executable    : " + file.canExecute());

        long lastModified = file.lastModified();
        String modifiedStr = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss")
                .format(new Date(lastModified));
        System.out.println("Last Modified : " + modifiedStr);
        System.out.println("-------------------------");
    }
}
