class A { 
    int a;
    void disp(){
        System.out.println("a in superclass" + a);
    }
}  
class B extends A{
    int b;
    B(int b1,int b2){
        a=b1;
        b=b2;
    }
    void disp(){
      System.out.println("b in subclass" + b);
      super.disp();
    }


}   

 public class super_class {
    public static void main(String[] args) {
        B obj= new B(2,4);
        obj.disp();


    }
    
}
