
class Nesttry{                  //!No argument to be passed here

     Nesttry(int a){
        
        try{

            if(a==1){                                         //!If a =1 , it will move out of the try block and then it will find the catch block for
                                                              //!  the respective exception which is not present in this method. So  Since the inner block does not catch this exception, it is passed on to the outer try block where it is handled.
                a= a/(a-a);
            }

            if(a==2){
                int arr[]= {2,3};
                System.out.println(arr[40]);
            }
        }
        catch( ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of bound " + e);
        }
    }


}
public class try_in_method {
    public static void main(String[] args) {
        int a= 2;

        try{
        int b= 42/a;
        System.out.println("The value of b is "+ b);
        Nesttry obj = new Nesttry(a);
      //  nesttry(a);


        }
        catch (ArithmeticException e){
            System.out.println("Divide by zero " + e);
        }

    }
}
