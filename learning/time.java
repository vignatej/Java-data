import java.util.Date;
public class time {
    public static void main(String[] args){
        System.out.println(System.currentTimeMillis());
        Date d = new Date();
        System.out.println(d.getTime()+" ");
        System.out.println(d.toString());
    } 
}
