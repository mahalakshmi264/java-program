import java.util.Scanner;

public class relationoperator {
    public static void main(String[] args)
    {
        int a;
        int b;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value a: ");
        a=sc.nextInt();
        System.out.println("enter the value b: ");
        b=sc.nextInt();


        System.out.println("a is greater: "+(a>=b));
        System.out.println("bis greater: "+(a<=b));
        System.out.println("a  & b is both: "  +(a==b));
        System.out.println("a & b is not equal: "+(a!=b));

    }
}
