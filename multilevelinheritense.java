  class four{
    public void print_geek() {
            System.out.println("Geeks");
        }
    }
    class tow extends four {
    public void print_for() {
            System.out.println("for");
        }
    }
    class three extends tow {

        public void print_lastgeek() {

            System.out.println("Geeks");
        }
    }
    public class multilevelinheritense{
        public static void main(String[] args) {
            three g = new three();
            g.print_geek();
            g.print_for();
            g.print_lastgeek();
        }
    }


