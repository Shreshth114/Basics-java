class load{
    public load(){
        System.out.println("Default constructor");
    }
    public load(int a){
        System.out.println("Parametrized constructor with parameter" + a );
    }
    
    public void add(int a,int b){
        System.out.println("The sum of" + a + "and" + b + " are " + (a+b));
    }
    public void add(int a,int b,int c){
        System.out.println("The sum of" + a + "and" + b +  "and" + c + " are " + (a+b+c));
    }

}
public class pgm_last {
    public static void main(String[] args) {
        load f1= new load();
        load f2= new load(2);
        f1.add(2,3);
        f1.add(2,3,5);
        
        
    }
    
}
