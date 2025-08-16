import java.util.Scanner;
public class scopeparameter {
    public static void main(String[] args) {
        System.out.println("bus booking process");
        busdemo();
    }
    public static void busdemo() {
        String name;
        String name1;
        String name2;
        int num;
        String continuejourney;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name");
        name = sc.nextLine();
        System.out.println("your fav nus name");
        name1 = sc.nextLine();
        System.out.println("where are you from");
        name2 = sc.nextLine();
        System.out.println("enter your amount");
        num = sc.nextInt();
        //  System.out.println("you like continue jurney..yes or no");
        //continuejourney=sc.next();
        if (num <= 1000) {
            System.out.println("you are welcome....your payment successfully...Enjoy your journey");
        } else {
            System.out.println("sorry...! your payment is failed");
        }
        {
            System.out.println("continue your travels......yes or no");
            continuejourney = sc.next();
        }
        while (continuejourney.equalsIgnoreCase("yes")) ;
        System.out.println("Thank you for using our ATM. Goodbye!");
        sc.close();
    }
}





