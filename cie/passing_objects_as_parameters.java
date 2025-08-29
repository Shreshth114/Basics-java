//!Also, Objects in Java are passed by reference, meaning modifications affect the original object.

class Fruit{
int a,b;

Fruit(int i,int j){
    a=i;
    b=j;
}


boolean equalityCheck(Fruit obj){               //remeber to put class name in the method parameter while passing objects as parameters
    return (a==obj.a && b== obj.b);             //!Main confusing line

//* Compares the "a" field of the current object (this.a) with the "a" field of the object passed as a parameter (obj.a).

}


} public class passing_objects_as_parameters {
    public static void main(String[] args) {
        Fruit f1= new Fruit(2,3);
        Fruit f2= new Fruit(2,3);
        Fruit f3= new Fruit(3,4);
        boolean res1= f1.equalityCheck(f2);          //passing object f2
        boolean res2= f1.equalityCheck(f3);

        System.out.println("f1==f2: " + res1 );
        System.out.println("f1==f3: " + res2 );

    }
}
