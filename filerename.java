import java.io.*;
public class filerename {
 public static void main(String[]args)
 {
     File f1=new File("C:\\Users\\aecer\\Desktop\\m");
     File f2=new File(("C:\\Users\\aecer\\Desktop\\s"));
     boolean data=f1.renameTo(f2);
     System.out.println(data);
 }
}
