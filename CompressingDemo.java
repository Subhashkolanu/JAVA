import java.io.*;
import java.util.zip.DeflaterOutputStream;
public class CompressingDemo{
    public static void main(String[] args) {
        try(
            FileInputStream in = new FileInputStream("Sample1.txt");
            DeflaterOutputStream out = new DeflaterOutputStream(new FileOutputStream("sample.def"));
        ){
            byte[] buffer = new byte[1024];
            int count;
            while((count = in.read(buffer))!=-1){
                out.write(buffer,0,count);
            }
            System.out.println("File compressed");
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}