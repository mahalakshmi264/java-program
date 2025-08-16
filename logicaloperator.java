import java.util.Scanner;

public class logicaloperator {
    public static void main( String[]args)
    {
        int a;
        int b;
        boolean and,or,not;

        Scanner sc =new Scanner(System.in);
        System.out.println("enter the value a: ");
        a= sc.nextInt();
        System.out.println("enter the value b: ");
        b= sc.nextInt();
        and=(a>b)&&(b>a);
        or=(a<b)||(a<b);
        not=(a!=b);
        System.out.println("and: "+and);
        System.out.println("or: "+or);
        System.out.println("not: "+not);





    }
}
