import java.util.Scanner;
public class fibonacci_series {
    public static void main(String[] args){
        int f=0,f1=0,f2=1,n;
        System.out.println("Enter till which number you want to print");
        Scanner sc= new Scanner(System.in);
        n=sc.nextInt();
        System.out.println(f1+ "\n" + f2);
        for(int i=2;i<n;i++){
            f= f1 + f2;
            System.out.println(f);
            f1=f2;
            f2=f;
            sc.close();
        }
    }
}
//using do-while loop:
//do(
//   f= f1 + f2;
//    System.out.println(f);
//  f1=f2;
//   f2=f;
//i++;;
//(while(i<n)
