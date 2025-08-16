import java.io.*;
import java.util.logging.Filter;

public class files {
    public static void main(String[]args) //throws IOException
    {
boolean present;

            File f1=new File("C:\\Users\\aecer\\Desktop\\kum");

           if( present=f1.exists())
           {
              // f1.delete();
               System.out.println("delete");
           }

           else {
               f1.mkdir();
               System.out.println("apati onnum illa ");
           }



    }
}
