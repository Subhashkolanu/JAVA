import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
public class FileWriterDemo{
    public static void main(String[] args){
        try{
            FileWriter fw = new FileWriter("sample1.txt");
            fw.write("I am Groot!");
            fw.close();
        }
        catch(FileNotFoundException fnfe){
            fnfe.printStackTrace();
        }
        catch(IOException ioe){
            ioe.printStackTrace();
        }
    }
}