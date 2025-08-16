import java.io.*;
public class filleconcept
{
    public static void main(String[]args)
    {
        boolean present;
       File f1=new File("C:\\Users\\aecer\\Desktop\\abcj\\a\\b\\c");
       present=f1.exists();
       if(present==false)

       f1.mkdirs();
       else
           System.out.println("file exists");

    }
}
