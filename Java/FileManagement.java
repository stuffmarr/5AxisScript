import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManagement{
    private final File IN;
    private final File OUT;
    public void adjustFile() throws IOException{ 
        try(BufferedReader reader = new BufferedReader(new FileReader(IN));
            BufferedWriter writer = new BufferedWriter(new FileWriter(OUT));){
                String line;
                while((line = reader.readLine()) != null){
                    writer.write(process());
                    writer.newLine();
                }
                writer.flush();
        }
    }
}