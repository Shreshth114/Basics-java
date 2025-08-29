/*class finalTest{
    static void demo(){
        try{
            throw new ArithmeticException("Arithmetic exception has occurred");
        }
        catch( ArithmeticException e){
            System.out.println(e);
            throw e;
        }
    }
}
public class aaa {
    public static void main(String[] args) {
        try{
            finalTest.demo();        //!remember to put the class name in dot 
        }
        catch(ArithmeticException f){
            System.out.println("error again catched" + f);
        }
    }
}
*/

class call_ref{
    int n=1;

    void method(){
        n= n + 5;
    }

}
public class aaa {
    public static void main(String[] args) {
        call_ref obj= new call_ref();
        System.out.println(obj.n);
        obj.method();
        System.out.println(obj.n);

        
    }
}
