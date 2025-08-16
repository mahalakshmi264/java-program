interface Vehicle {
     void cycle();
     void motor();
}
interface birds
{
     void cycle();
     void motor();
}
 class animals implements Vehicle ,birds {
     public void cycle() {
         System.out.println("cycle is toe tier");
     }
     public void motor() {
         System.out.println("moto is speed ");
     }
 }
 class interface1 {
         public static void main(String[] args) {
            animals ob = new animals();
             ob.cycle();
             ob.motor();
         }
}

