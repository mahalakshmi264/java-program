public class stringbuilder {
    public static void main(String[]args)
    {
        //String a="icanio";
        StringBuffer sc=new StringBuffer("icanio");
        System.out.println(sc);

        sc.append("technologies");
        System.out.println(sc);
        sc.insert(3,"technology");//3 num not used
        System.out.println(sc);
        sc.delete(2,5);
        System.out.println(sc);
        sc.replace(0,3,"technology");
        System.out.println(sc);
        sc.reverse();
        System.out.println(sc);




    }
}
