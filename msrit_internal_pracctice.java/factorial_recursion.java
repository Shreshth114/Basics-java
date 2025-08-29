                          //!Solved using class 
class fact{
                                          //!No variable declared in class as no need of it
    public int calculation(int a){
    if(a==0 || a==1) 
    return 1;
    else 
    return a* calculation(a-1);
    }
}

public class factorial_recursion {
        public static void main(String[] args) {
       int n=5;
     
       fact f1= new fact();
       int c=f1.calculation(n);

       System.out.println(c);
    }
}
