public class returntype {
    public static void main(String[]args)
    {

     int result= number(2,3);
        System.out.println("multiple tow numbers "+result);
    }
    public static int number(int a,int b)
    {
        System.out.println("enter value "+a+" "+b+" ");
       int result=a*b;
        return result ;
    }
}
