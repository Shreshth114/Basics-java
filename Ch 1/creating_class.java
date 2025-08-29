class employee{              //creating a class called employee
    int id;
    int salary;        
                //!remember if defining a string like string name, s has to be capital in String name;

    public void details(){                //Created a method inside class two print details(works similar to a function)
        System.out.println("The id number is: " + id);
        System.out.println("The salary is: " + salary);
    } 
}
public class creating_class {           //creating another class 
    public static void main(String[] args) {
        employee shreshth = new employee();  // Creating an object 'shreshth' of the 'employee' class
        
        // now, Assigning values to the object's fields
        shreshth.id=1;
        shreshth.salary=100000;
        shreshth.details();
    }
    
}
