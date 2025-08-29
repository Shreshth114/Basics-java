//! THe file name should match the public class name (which is B here)or vice versa


// Parent class A
class A {  
    protected void msg() {  
        System.out.println("Hello");  
    }  
}  

//* Child class B extending A  ( extending class is called child class)

class B extends A {  
    public static void main(String args[]) {  
        B obj = new B();                 //! Remember to put class name of child class and not parent class
                                         //? means don't write A obj=new A();   !!!
        obj.msg();  // Calling protected method from parent class
    }  
}  
