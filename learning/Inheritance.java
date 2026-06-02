
class A{
    public int a = 1;
    A(int x){
        System.out.println("obj created"+a);
    }
    void printA(){
        System.out.println(a);
    }
}
class B extends A{
    public int b = 12;
    B(){
        super(2);
        super.a=123;
    }
    @Override
    void printA() {
        super.printA();
    }

    public String toString(){
        return "123";
    }
}

public class Inheritance {
    public static void main(String[] args) {
        A a = new A(13);
        B b = new B(); b.a=100000;
        System.out.println("hello"+a.a+b.b+b.a);
        b.printA();
        System.out.println(b.toString());

        if(b instanceof A){
            System.out.println("yesss");
        }else{
            System.out.println("no");
        }
        if(b instanceof B){
            System.out.println("yesss");
        }else{
            System.out.println("no");
        }

        if(a instanceof B){
            System.out.println("yesss");
        }else{
            System.out.println("no");
        }

        if(a instanceof Object){
            System.out.println("yesss");
        }else{
            System.out.println("no");
        }

        A c = b;
        System.out.println(c.a);

        B bq = (B) c;
        System.out.println(bq.b);
        
        
    }
}
