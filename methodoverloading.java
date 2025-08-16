public class methodoverloading {
    public static void main(String[]args)
    {
        mobile oj=new mobile();
       fruites oj1=new fruites();
        oj.android(32.4f);
        oj.android(100);
       // oj1.android(328774849585893L);
        oj1.android(567788989);
    }}
     class mobile
    {
        public static void android(float amount)
        {
            System.out.println("new version"+amount);
        }
        public static void android(int amount)
    {
        System.out.println("mobile amount"+amount);
    }}
    class  fruites
    {
        public void android(long bear)
        {
            System.out.println("long:"+bear);
        }
    }

