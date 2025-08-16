public class inhertence {
    int salary = 60000;
}
class Engineer extends inhertence {
    int benefits = 10000;
}
class Gfg {                                         //method not use
    public static void main(String args[]) {
        Engineer E1 = new Engineer();
        System.out.println("Salary: " + E1.salary);
        System.out.println("Benefits: " + E1.benefits);
    }
}
