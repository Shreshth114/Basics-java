// Abstract superclass
abstract class Animal {
    // Abstract method (no implementation)
    abstract void makeSound();

    // Concrete method (has implementation)
    void eat() {
        System.out.println("This animal is eating.");
    }
}

// Subclass that provides implementation for the abstract method
class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Cat meows");
    }
}

public class aaa {
    public static void main(String[] args) {
        Animal myDog = new Dog();  // Allowed because Dog is a subclass
        myDog.makeSound();         // Output: Dog barks
        myDog.eat();               // Output: This animal is eating.

        Animal myCat = new Cat();
        myCat.makeSound();         // Output: Cat meows
        myCat.eat();               // Output: This animal is eating.
    }
}
