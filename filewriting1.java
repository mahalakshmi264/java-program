//import java.io.File;
import java.io.*;
//import java.io.FileWriter;
public class filewriting1 {
    public static void main(String[] args) {
        File f1 = new File("C:\\Users\\aecer\\name\\java.jpg");

        try {
            f1.createNewFile();
            FileWriter w=new FileWriter(f1);
            w.write("Spring boot");
            w.flush();
            w.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }}

