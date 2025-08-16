import java.util.Scanner;

public class login {
    public static void main(String[] args) {
        String mailid;
        String password;
         String mailid1 = "icanio";
        String password1= "Welcome2icanio";
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the mail id");
        mailid= sc.nextLine();
        System.out.println("enter the password");
        password = sc.next();
        if (mailid1.equals(mailid) && password1.equals(password)) {
            System.out.println("login successfull");
        }
        // else if(password1.equals(password))
        //{
        //  System.out.println("login process error");
        //}
        else
            System.out.println("login denied");


    }
}
