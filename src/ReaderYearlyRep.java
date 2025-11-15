import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReaderYearlyRep {

    static String readFileContentOrNull(String path) {
        try {
            return Files.readString(Path.of(path));
        } catch (IOException e) {
            System.out.println("Невозможно прочитать файл с годовым отчётом");
            return null;
        }
    }



}