import java.util.Scanner;

public class whileloop {
    public static void main(String[] args) {
        int n;
        int a;
        int sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number a");
        n = sc.nextInt();
        while (n != 0) {
            //if(n%2==0)
            //elas()

            a = n % 10;
            sum = sum * 10 + a;
            n = n / 10;
        }
        System.out.println("reverse valu :" + sum);
    }

}
