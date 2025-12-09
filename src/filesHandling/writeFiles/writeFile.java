package filesHandling.writeFiles;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class writeFile {
    // 4 способа записи в файл
    /*
    FileWriter - для маленьких и средних по размеру текстовых файлов
    BufferedWriter - для больших текстовых файлов
    PrintWriter - для структурированных данных(отчеты или логи)
    FileOutputStream - для бинарных файлов(картинки, аудиофайлы и т.д.)
    */
    public static void main(String[] args) {
        
        String filePath = "./src/filesHandling/text.txt";
        String textContent = """
                roses are red
                violets are blue
                i'm learning java
                that's what i should do
                """;
        
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(textContent);
            System.out.println("the file has been written");
        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file location");
        } catch(IOException e) {
            System.out.println("could not write file");
        }
    }
}
