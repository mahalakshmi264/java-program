import java.io.*;
import java.util.Scanner;
    public class filereading1 {
        public static void main(String[] args) {
            File f1 = new File("C:\\Users\\aecer\\Documents.text.f");

            try {
                f1.createNewFile();
                FileWriter w=new FileWriter(f1);
                w.write("Spring boot");
                w.flush();
                w.close();
                FileReader r=new FileReader(f1);
                Scanner scan=new Scanner(f1);
            while (scan.hasNextLine())
            {
                String name=scan.nextLine();
                System.out.println(name);
            }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
}}
