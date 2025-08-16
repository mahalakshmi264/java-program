import java.util.Scanner;

public class calculator {
    public static void main(String[]args)
    {
        int a;
        int b;
         int select;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value a: ");
        a= sc.nextInt();
        System.out.println("enter the value b: ");
        b=sc.nextInt();
        System.out.println("1.+\n 2.-\n 3.*\n 4./");
        select=sc.nextInt();
        switch (select)
        {
            case 1:
                System.out.println("result: "+(a+b));
                break;
            case 2:
                System.out.println("result: "+(a-b));
                break;
            case 3:
                System.out.println("result: "+(a*b));
                break;
            case 4:
                System.out.println("result: "+(a/b));
                break;
            default:
                System.out.println(" not available number");
        }



    }
}
