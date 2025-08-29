import java.util.Scanner;
public class factoriral {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int fac=1;
        System.out.println("Enter the number");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){         //remember to start from 1 and continue till =n
            fac*=i;
        }
        System.out.println(fac);
        sc.close();
    }
}
