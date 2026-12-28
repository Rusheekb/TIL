package lessons;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class L58_WriteFiles{
    public static void main(String[] args) {

        String filepath = "src/test.txt";
        String testContent = "I like pizza\nIt's really good\nBuy me pizza";
        
        try(FileWriter writer = new FileWriter(filepath);){
            writer.write(testContent);
            System.out.println("File has been written");
        } catch(FileNotFoundException e){
            System.out.println("Could not locate file location");
        } catch(IOException e){
            System.out.println("Could not write file");
        }
    }
}
