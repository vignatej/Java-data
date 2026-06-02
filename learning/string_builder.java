public class string_builder {
    public static void main(String[] args) {
        StringBuilder s = new StringBuilder("asdfgh");
        s.append(0);
        s.append("asd");
        s.append('c');
        s.append(false);
        char[] c = {'a','e'}; s.append(c);
        System.out.println(s.toString());
        s.insert(5, "vigna");
        System.out.println(s.toString());
        s.delete(0,2);
        System.out.println(s.toString());
        s.deleteCharAt(1);
        System.out.println(s.toString());
        s.reverse();
        System.out.println(s.toString());
        s.replace(0,3,"hello bros -- ");
        System.out.println(s.toString());
        s.setCharAt(0, '2');
        System.out.println(s.toString());
        System.out.println(s.capacity());
        System.out.println(s.substring(2, 4));
        System.out.println(s.length());
        

    }    
}
