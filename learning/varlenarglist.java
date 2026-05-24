public class varlenarglist {
    static void print_lens(double... a){
        System.out.println(a.length);
        for(double w: a) System.out.print(w+" ");
        System.out.print("\n");
    }
    static void print_more(double[]... a){
        System.out.println(a.length);
        for(double[] j: a) System.out.print(j.length+" ");
    }
    public static void main(String[] args){
        double[] as = {1,2,4,2};
        print_lens(as);
        print_more(as, new double[] {12,22}, new double[22]);

    }
}
