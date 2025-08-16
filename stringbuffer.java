public class stringbuffer {
    public static void main(String[] args) {
        String name="    icanio Technologies ";
        System.out.println("name length: "+name.length());
        System.out.println(name.contains("system"));
        System.out.println(name.charAt(4));
        System.out.println(name.startsWith("icanio Technologies"));
        System.out.println(name.endsWith("icanio"));
        System.out.println(name.indexOf("n"));
        System.out.println(name.lastIndexOf("s"));
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        String a=String.join("/","o1","05","2003");
        System.out.println(a);
        String b=String.join(":","12","05pm");
        System.out.println(b);
        System.out.println(name.trim());
        System.out.println(name.isEmpty());
        System.out.println(name.replace("icanio","technology"));
        System.out.println(name.hashCode());





    }
}
