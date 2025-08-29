 //!In Java, constructors do not have a return type, not even void. By 
 //!adding a return type, you are defining methods, not constructors.

//!The constructor names should match the class name!
 class Load{ 
    public Load (){ 
       System.out.println("Default Constructor"); 
   } 
    public Load (int x) { 
       System.out.println("Parametrized Constructor  is " + x);  
   }
   public void add(int x, int y) { 
       System.out.println("Sum is " + (x + y));  
   } 
   public void add(int x, int y, int z) { 
       System.out.println("Sum is " + (x + y + z));  
   } 
}
class method_constructor_overloading { 
    public static void main(String args[]) { 
        Load obj = new Load(); 
        Load obj1 = new Load(2);                  //?putting 2 will run the 2nd code 

     //!   You are trying to call constructors as if they were methods "obj.Load()", which is incorrect!
        //obj.Load();
        //obj.Load(2);
        obj1.add(1, 2); 
        obj1.add(1, 2, 3); 
    } 
}