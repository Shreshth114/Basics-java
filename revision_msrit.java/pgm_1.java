import java.util.Scanner;
class operators{
    public void relational(int a,int b){
        System.out.println(a + ">" + b + " is " + (a>b));
    }
    public void arithmetic(int a,int b){
        System.out.println(a + "+" + b + "is " + (a+b));
    }
}
public class pgm_1{
    public static void main (String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the two numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        operators O=new operators();
        O.relational(a,b);
        O.arithmetic(a,b);
        sc.close();
    }
}
