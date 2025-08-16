public class methodoverwritting {
    public static void main(String[] args) {
        bike ob2 = new bike();
        ob2.motor();
        car ob1 = new car();
        ob1.motor();
        vehicals ob3=new vehicals();
        ob3.motor();
    }
}
    class vehicals {
        public void motor() {
            System.out.println("yamaha is bike");
        }
    }

    class car extends vehicals {
        public void motor() {
            System.out.println("boolet");
        }
    }

    class bike extends vehicals {
        public void motor() {
            System.out.println("herohonda");
        }
    }



