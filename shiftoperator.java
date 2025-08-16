import java.util.Scanner;

public class shiftoperator {
    public static void main(String[]args)
    {
        int a;
        int b;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value a: ");
        a=sc.nextInt();
        System.out.println("enter the value b: ");
        b=sc.nextInt();
        System.out.println("left shift operator: "+(a<<b));
        System.out.println("right shift operator: "+(a>>b));
    }
}
