import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class files {
    public static void main(String[] args) throws Exception{
        java.io.File f = new java.io.File("learning\\helio.txt");
        System.out.println(f.exists());
        System.out.println(f.length()+"bytes");
        System.out.println(f.canRead());
        System.out.println(f.canWrite());
        System.out.println(f.lastModified());
        try(
            java.io.PrintWriter pw = new java.io.PrintWriter(f);
        ){
            pw.append("123");
            pw.println(90000);
            pw.println(9000000);
            pw.close();
        }
        Scanner sc = new Scanner(f);
        int a = sc.nextInt();
        System.out.println(a);
        a = sc.nextInt();
        System.out.println(a);
        
    }   
}
