public class recursion {
    public static void main(String[] args) {
           // int number = 5;
            int result = factorial(5);
            System.out.println("Factorial of " + " " + " is: " + result);
        }
        public static int factorial(int n) {
            if (n == 1) {
                return 1;
            } else {
                return n * factorial(n - 1);
            }
        }
    }


