import java.io.*;
public class FileRead{
    public static void main(String[] args) throws IOException,FileNotFoundException{
        File inp;
        FileReader freader;
        inp = new File("Sample1.txt");
        freader = new FileReader(inp);
        int c;
        while((c=freader.read())!=-1)
            System.out.print(c);
        freader.close();
    }
}