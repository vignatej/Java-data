import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;
public class array_list {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<String>();
        a.add("asd"); a.add("fgh");
        a.add(0, "qwe");
        for(String i: a) System.out.print(i+" ");
        System.out.println("---------------");
        System.out.println(a.contains("fgh"));
        System.out.println(a.contains("fghl"));
        System.out.println(a.get(0)+a.get(1));
        System.out.println(a.size());
        System.out.println(a.indexOf("123"));
        System.out.println(a.indexOf("asd"));
        for(String i: a) System.out.print(i+" ");
        System.out.println("---------------");
        a.set(0, "111112222");
        for(String i: a) System.out.print(i+" ");
        System.out.println("---------------");
        // a.clear();
        // for(String i: a) System.out.print(i+" ");
        // System.out.println("---------------");
        a.add(0, "9878");
        for(String i: a) System.out.print(i+" ");
        System.out.println("---------------");
        // Collections.sort(a);
        // for(String i: a) System.out.print(i+" ");
        // System.out.println("---------------");
        a.sort(null);
        for(String i: a) System.out.print(i+" ");
        System.out.println("---------------");
        a.sort((String s1, String s2) -> s2.compareTo(s1));
        for(String i: a) System.out.print(i+" ");
        System.out.println("---------------");
        
        Integer[] q = {1,3,2,6,4,3};
        ArrayList<Integer> al = new ArrayList<Integer>(Arrays.asList(q));
        al.sort(null);
        for(Integer i: al) System.out.print(i);
        Integer[] qqq = new Integer[al.size()];
        al.toArray(qqq);
        for(Integer i: qqq) System.out.print(i);
        int aa = java.util.Collections.max(al);
        System.out.println(aa);
        int ab = java.util.Collections.min(al);
        System.out.println(ab);

    }
}
