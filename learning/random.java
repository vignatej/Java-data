import java.util.Random;
public class random {
    public static void main(String[] args) {
        Random r = new Random();
        System.out.println(r.nextBoolean());
        System.out.println(r.nextDouble());
        System.out.println(r.nextInt());
        System.out.println(Math.random());
        Random r1 = new Random(100);
        System.out.println(r1.nextDouble());
        
    }   
}
