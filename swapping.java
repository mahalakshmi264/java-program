import java.util.Scanner;
public class swapping {
    public static void main(String[] args) {
        int i;
        int j;
        int k;     //temperavery veriable create
        // i=i+j;
        //j=i-j;
       // i=i-j;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number a: " );
        i = sc.nextInt();
        System.out.println("enter the number b: " );
        j = sc.nextInt();
        System.out.println("before swapping: "+i+" "+j);
        k = i;
        i = j;
        j= k;
        System.out.println(" after  the number:  " + i + " " + j);
    }
}













