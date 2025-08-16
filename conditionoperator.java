import java.util.Scanner;

public class conditionoperator {
    public static void main(String[]args)
    {
        String apple,mango,condition;      //integer use
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name a: ");
        apple= sc.nextLine();
        System.out.println("entre the name b: ");
        mango=sc.nextLine();
        condition=(apple.equals(mango))?(apple):(mango);//(a>b)?(a):(b);
        System.out.println("final name: "+condition);

    }
}
