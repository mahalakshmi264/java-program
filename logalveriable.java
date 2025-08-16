public class logalveriable {
    public static double Area(double radius) {
        double area = radius * radius * 3.14;

        return area;
    }
    public static void main(String[] args) {   //float not use
        double radius = 4.2;
        double answer = Area(radius);
       System.out.println(answer);

    }
}


