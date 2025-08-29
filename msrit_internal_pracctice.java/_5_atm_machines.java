import java.util.Scanner;

public class _5_atm_machines {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    double bal=0;
    double amount,deposit;
    boolean ch=true;   
    while(ch){        //!Made condiiton everytime true so that code never exits
    System.out.println(" Enter for\n1. withdraw\n 2. deposit\n 3. check Balance\n 4 Exit\n");
    int choice= sc.nextInt();
    switch(choice){
        case 1: if(bal==0) {System.out.println("No cash avaiable to withdraw"); break;}        //Remember to put break statement in if statemen also
                else{ System.out.println("Enter the amount you want to withdraw");
                amount=sc.nextInt();
                System.out.println("INR" + amount + "has been withdrawed from your account");
                bal=bal-amount;
                break;           //remember to put break statement after each case
    }

        case 2: System.out.println("Enter the amount you want to deposit");
                deposit=sc.nextInt();
                System.out.println("INR" + deposit+ "has been deposited to your account");
                bal=bal+deposit;
                break;

        case 3: System.out.println("Account balance is INR"+ bal);
                break;
        case 4: System.out.println("Thank you,exit");
                ch=false;                //!So, it exits the switch 
                    //System.exit(0);      //!Or write this to exit the switch, its not scanner.exit(0) !!
                break;

        default: System.out.println("Invalid choice");

    }
  //  sc.close();            //!Remember not to close the scaner statement !

    }
}}
