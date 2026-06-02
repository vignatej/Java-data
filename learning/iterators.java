import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
public class iterators {
    public static void main(String[] args) {
        Collection<String> c = new ArrayList<>();
        c.add("hello"); c.add("vigna"); c.add("wauuuu???");
        c.add("njoyyyyy....");
        Iterator<String> i = c.iterator();
        while(i.hasNext()){
            String cs = i.next();
            if(cs=="hello"){
                i.remove();
                continue;
            }
            System.out.println(cs);
        }
    }    
}
