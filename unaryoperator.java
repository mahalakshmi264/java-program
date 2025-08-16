import java.util.Scanner;

public class unaryoperator {
    public static void main(String[] args) {
        int a;
        int b;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the a value: ");
        a = sc.nextInt();
        System.out.println("enter the b value: ");
        b = sc.nextInt();
        System.out.println("post increament: " + (a++));
        System.out.println("post increament: " + (a));
        System.out.println("pre increament: " + (++a));
        System.out.println("pre increament: " + (++b));//b=10
        System.out.println("pre decreament: " + (a));
        System.out.println("pre decreament: " + (--b));

    }
}
