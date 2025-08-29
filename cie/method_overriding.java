//?Method overriding in java
//!Method overriding occurs only when the names and the type signatures of the two methods are identical.
//!If they are not, then the two methods are simply overloaded.

// Superclass
class A {
    void show() {
        System.out.println("Method in superclass A");
    }
}

// Subclass B overriding show() method of A
class B extends A {
    void show() {
        System.out.println("Overridden method in subclass B");
    }
}

// Main class
class MethodOverridingExample {
    public static void main(String args[]) {
        B obj = new B();
        obj.show();               // This calls show of B but not of A
    }
}



//!Explanation why method overriding can't be done in constuctors

class Parent{
    Parent(){
        System.out.println("We are in the superclass");
    }
}
class Child extends Parent{
   //! Parent();        It will show compilation error as constructor has the same name as class and here class name is child. So if we have to make a 
    Child(){           //! constructor here we have to name it as child and thus since there are diff names in superclass and sublcass there is no scene of method overriding
        System.out.println("We are in the subclass");
        super();         //!We can use super to call the superclass constructor
    }
}


public class method_overriding {
    public static void main(String[] args) {
        Child obj=new Child();
        //Constructor would automatically get called as soon as the object is defined
    }
}
