public class strings {
    public static void main(String[] args) {
        String a = new String("asd");
        String b = "asd"; String c = "asd";
        String d = new String("asd");
        System.out.println(String.valueOf(a==b) + " " + a.equals(b));
        System.out.println(a==c || b==c);
        System.out.println(a==d);

        System.out.println("----------------");

        char[] ca = {'a', 'q', 'r', 'q', 'w'};
        String s = new String(ca);
        System.out.println(s);

        System.out.println("----------------");

        String[] asq = s.split("q");
        for(String i: asq) System.out.println(i);
        
        
        System.out.println("----------------");
        char[] chra = s.toCharArray();
        for(char i: chra) System.out.print(i);
        

    }   
}
