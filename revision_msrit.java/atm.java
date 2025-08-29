import java.util.Scanner;
public class atm {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double bal=0;
        double amount,deposit;
        boolean ch=true;
        
        while(ch){
        System.out.println("Enter\n 1.Withdraw\n 2.Deposit\n 3.Check Balance\n 4.Exit\n");
        int choice=sc.nextInt();
        
            switch(choice){
                case 1: if(bal==0)   {System.out.println("NO MONEY"); break;}
                else {
                System.out.println("Enter amount to withdraw");
                amount=sc.nextInt();
                bal=bal-amount;
                break;
               }
              
             

            case 2: System.out.println("Enter deposit amount");
            deposit=sc.nextInt();
            bal=bal+ deposit;
            break;

            case 3: System.out.println("BAlance is" + bal);
            break;

            case 4: System.out.println("Thank you exit");
            ch=false;
            break;

            default: System.out.println("Invalid choice");
            }
            
        }

       sc.close();
    }
}
