import java.io.FileWriter;
import java.io.IOException;

public class Checked 
{
    public static void main(String[] args) throws IOException
    {
        //FileWriter writer = new FileWriter("D:/data.txt");
        
        
        try{
            FileWriter writer = new FileWriter("D:/data.txt");
        }
        catch(IOException e){
            System.out.println("File not found. Try again.");
            //e.printStackTrace();
            System.out.println(e);
        }
        
    }
}