package filesHandling.readFile;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class readFile {
    // 3 способа прочитать файл
    /*
    BufferedReader + FileReader - для чтения файлов построчно
    FileInputStream - для бинарных файлов(картинки, аудиофайлы и т.д.)
    RandomAccessFile - отлично для чтения/записи отдельных частей больших файлов
    */
    public static void main(String[] args) {
        String filePath = "./src/filesHandling/text.txt";
        
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("could not locate file");
        } catch (IOException e) {
            System.out.println("something went wrong");
        }
    }
}
