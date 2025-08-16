import java.util.Scanner;

public class Arithmeticoperator {
    //import java.util.*;


        public static void main(String[]args)
        {
            int a;
            int b;
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the value a: ");
            a=sc.nextInt();

            System.out.println("enter the value b: ");
            b=sc.nextInt();
           // System.out.println("Arithmetic");

            System.out.println("addition: "+(a+b));
            System.out.println("subtraction: "+(a-b));
            System.out.println("multiplication: "+(a*b));
            System.out.println("division: "+(a/b));
            System.out.println("madulo: "+(a%b));

        }

    }


