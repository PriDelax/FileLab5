import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;


public class GoOnCopy {
    public static void GoOnCopyFiles(Path file1, Path file2) {
        long start_time = System.nanoTime();

        try {
            // Копирование первого файла
            Files.copy(file1, file2, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Файл " + file1 + " скопирован в " + file2);
        } catch (IOException e) {
            System.err.println("Ошибка при копировании файлов: " + e.getMessage());
            e.printStackTrace();
        }
        long end_time = System.nanoTime();
        long doing_time = (end_time - start_time);
        System.out.println("Время выполнения: " + doing_time + " наносекунд");
    }
}