import java.util.Scanner;
import java.util.Arrays;
public class array{
    static void print(String s){
        System.out.println(s);
    }
    static void print(double s){
        System.out.println(s);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        print("hello");
        // double[] arr = {1,2,3,4};
        // print(arr[0]);
        // double[] hel = new double[100];
        // print(hel[10]);
        // print(hel.length);
        // double[] arr = new double[3];
        // for(double i: arr){print(i);}
        // for(int i = 0;i<arr.length;i++) 
        //     arr[i]=sc.nextDouble();
        
        // for(double i: arr){print(i);}
        // double[] fir = {1,2,3,4};
        // double[] sec = new double[5];
        // System.arraycopy(fir, 1, sec, 0, 2);
        // for(double i: sec) print(i);
        double[] d = {1.2,5, 0, 2,33, -6};
        Arrays.sort(d, 1, 3);
        System.out.println(Arrays.toString(d));
        Arrays.sort(d);
        System.out.println(Arrays.toString(d));
        int p = Arrays.binarySearch(d, 4.12);
        System.out.print(p);
        char[] cc = new char[10];
        for(char c: cc) System.out.print(c);
        sc.close();
    }

}