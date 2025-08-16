import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class methodargument {
    public static void main(String[] args) {
      //  System.out.println("method argument");
       // adding("maha", "laks");
        compare();
        numbers();
    }
    // public static void compare(String name1, String name2) {
   public static void compare() {
       String name1;
       String name2;
      Scanner sc = new Scanner(System.in);
       System.out.println("enter the name 1 ");
       name1 = sc.nextLine();
       System.out.println("enter the name 2 ");
       name2 = sc.next();
       if(name1.equals(name2))
       {
           System.out.println("both equal");
       }
       else
       {
           System.out.println("not equal");
       }
    }
   public static void numbers()
   {
       int a;
       int b;
      Scanner sc=new Scanner(System.in);
       System.out.println("enter the number a: ");
       a=sc.nextInt();
       System.out.println("enter the number b: ");
       b=sc.nextInt();
       System.out.println("final value : "+(a+b));

   }
}

       // System.out.println("user defined method: "+(a-b));

