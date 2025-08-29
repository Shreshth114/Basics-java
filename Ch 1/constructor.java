class employee{              //creating a class called employee
    int id;
    int salary;        
                       //!remember if defining a string like string name, s has to be capital in String name;


    public void details(){                //Creatned a method inside class to print details(works similar as a function)
        System.out.println("The id number is: " + id);
        System.out.println("The salary is: " + salary);
    } 

    //adding a constructor
    public employee(int n, int s){                   //works similar to a function
        id=n;
        salary=s;
    }
}

public class constructor {           //creating another class 
    public static void main(String[] args) {
        employee shreshth = new employee(2,10);  // Creating an object of the 'employee' class
        
        // now, Assigning values to the object's fields
        // shreshth.id=1;
        // shreshth.salary=100000;
        //!Now, no need of all this above lines
        shreshth.details();
    }
    
}
