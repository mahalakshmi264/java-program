import java.util.Scanner;

public class assignmentoperator {
    public static void main(String[]args)
    {
        int a=20;
        int b=10;
        int c=20;
        int d=30;
        //Scanner sc =new Scanner(System.in);

        System.out.println( "before value " +a +" "+b+" "+c+" "+d);
        a+=10;
        b+=5;
        c*=2;
        d/=5;

        System.out.println("after value "+a+" "+b+" "+c+" "+d);

    }
}
