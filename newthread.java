import java.io.*;

    //import java.util.Scanner;
    class phone extends Thread {

        public void run() {

            System.out.println("enter your name");
        }
    }

            class newthread {
                public static void main(String[] args) {
                    //Scanner m1 = new Scanner(System.in);
                    phone use = new phone();
                    //System.out.println("enter your name");
                    // String name=m1.nextLine();
                    use.start();
                }
            }
        




