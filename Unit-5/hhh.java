class Excep{
    static void demoex(int a){
        try{
            if( a==1) 
            a= a/(a-a);

            if(a==2){
                int c[]= { 1,2,3};
                c[40]=45;
            }
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
            
        }
    }
}
public class hhh {
    public static void main(String[] args) {
        try{
            int a=50;
            int b=args.length;
            int c= a/b;
            Excep.demoex(c);

        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
        
        
    }
}
