class A{
    int a=3;
}
class B extends A{
    int a=5;
    
    void disp(){
        System.out.println(a);
        System.out.println(super.a);
    }
}

public class fff {
    public static void main(String[] args) {
        B obj= new B();
        obj.disp();
       
    }
}
