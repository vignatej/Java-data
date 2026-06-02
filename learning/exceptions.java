import java.io.IOError;
import java.io.IOException;
import java.util.Scanner;

class custExc extends Exception{
    int r;
    custExc(int qwe){
        super("invalid r: "+qwe);
        r = qwe;
    }
}

public class exceptions{
    public static int m1() throws Exception{
        throw new IOException("srhfjvrgjbhf");
        // return 0;
    }
    public static void main(String[] args) {
        // int a = 1; int b = 0;
        // if(b==0){
        //     throw new ArithmeticException("ufffaaa");
        // }
        // div0exc(2, 0);
        // Scanner sc = new Scanner(System.in);
        // int q = sc.nextInt(); int w = sc.nextInt();
        // try{
        //     System.out.print(q/w);
        // }catch(Exception e){
        //     System.out.println(e.toString());
        // }

        try{
            m1();
        }catch(ArithmeticException e){
            System.out.println("arith");
            System.out.println(e.toString());
        }catch(Exception e){
            System.out.println("e");
            System.out.println(e.toString());
            System.out.println(e.getMessage());
            e.printStackTrace();
        }finally{
            System.out.println("finally");
        }
        try{
            throw new custExc(123);
        }catch(Exception e){
            System.out.println(e.getMessage());
            System.out.println(e.toString());
            e.printStackTrace();
        }
    }

    public static int div0exc(int a, int b){
        return a/b;
    }

}