public class classes{
    public static void main(String[] args){
        A a = new A();
        System.out.println(a.rad);
        A b = new A(); b.setRad(12);
        System.out.println(b.rad+", "+a.rad+", ");
        // b=null;
        // System.out.println(b.rad+", "+a.rad+", ");
        
        
    }
};
class A{
    double rad = 123;
    final int a;
    final static int b=22;
    A(){
        for(int i = 0;i<100;i++){};
        // double c = 1234;
        a=11222;
    }
    A(int q){
        a=q;
    }
    void setRad(int r){
        rad=r;
    }
}