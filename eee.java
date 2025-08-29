class demo{
    int a=5;

    void method(){
        System.out.println(a);
    }
    
}
 class finaldemo extends demo{
    int b=4;
                           //!cannot write print statemnt without a method or constructor directly after the local_var
    void disp(){
        System.out.println((a*b));                        
    }

 }
    public class eee {
        public static void main(String[] args) {
            finaldemo obj= new finaldemo();
            obj.disp();
        }
    
}
