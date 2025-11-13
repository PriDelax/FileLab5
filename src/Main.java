import java.nio.file.Path;
import java.nio.file.Paths;
public class Main {
    public static void main(String[] args) {
        Path firstfile = Paths.get("D:\\for_lab_6\\firstfile.txt");
        Path first_anotherfile = Paths.get("D:\\no_lab_6\\firstfile.txt");
        Path secondfile = Paths.get("D:\\for_lab_6\\secondfile.txt");
        Path secondfile_another = Paths.get("D:\\no_lab_6\\secondfile.txt");
        Thread thread1 = new Thread(() -> ParallelCopy.ParallelCopyFiles(firstfile, first_anotherfile));
        Thread thread2 = new Thread(() -> ParallelCopy.ParallelCopyFiles(secondfile, secondfile_another));

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        GoOnCopy.GoOnCopyFiles(secondfile_another, secondfile);
    }
}