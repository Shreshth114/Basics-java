public class lifetime {

    int x=5;
    public static void main(String args[]){

        int x=10;
        
            lifetime y= new lifetime();
            System.out.println(y.x);
        
       // y=100;
        System.out.println(x);
    }
    
}
