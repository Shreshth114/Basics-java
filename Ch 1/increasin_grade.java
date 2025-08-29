import java.util.Scanner;
public class increasin_grade{

    public static void main(String[] args) {
        int x;
        System.out.println("enter the value: ");
        Scanner sc= new Scanner(System.in);
        x= sc.nextInt();
        System.out.println("your grade is" + (x+8));
        sc.close();
        
    }
}
