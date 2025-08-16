import javax.swing.*;
import java.util.Scanner;

public class age {
    public static void main(String[] args) {
        int Age;                             //nested if
        int weight;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age");
        Age = sc.nextInt();
        System.out.println("enter the weight");
        weight = sc.nextInt();
        if (Age >= 18) {
            if (weight >= 50) {
                System.out.println("eligible for blood donate");
            } else {
                System.out.println("weight is less then");

            }}
             else

            {
                System.out.println("not blood donate");
            }
        }
    }






