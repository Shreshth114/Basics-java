//?Method overloading is creating a class with two or more methods with same name but having different parameters

               //!Method-1 
// public class methods{

//     static int function(int x,int y){
//         return x+y;
     
//      }
     
//     public static void main(String []args){
//         int a=4;  
//         int b=2;
//         int c;
//         c=function(a,b);
//         System.out.println(c);
  
//     }
// }
                                     //!Method-2 ( Without using static)


public class methods{
    public int function(int x,int y){
        return x+y;
     }
    public static void main(String []args){
        int a=4;  
        int b=2;
        int c;
        methods obj= new methods();   //file name
        c= obj.function(a,b);                               //method name
        System.out.println(c);

    }
}