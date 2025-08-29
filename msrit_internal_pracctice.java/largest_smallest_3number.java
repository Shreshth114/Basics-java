import java.util.Scanner;     //Remember s is capital

public class largest_smallest_3number {
    public static void main(String[] args) {
        System.out.println("Enter the 3 numbers:");
        int a,b,c;
        Scanner sc= new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();

        int largest= (a>b && a>c)?a:(b>c && b>a)?b:c;
        System.out.println("The largest of the three numbers is: "+ largest);

        sc.close();

    }
}
