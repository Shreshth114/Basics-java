import java.util.Scanner;
class info{
    int USN;
    String name;
    double percentage;

    public info(int u, String n, double p){
        this.USN=u;
        this.name=n;
        this.percentage=p;
    }

    public void display(){
        System.out.println("\n" + this.USN + "\t" + this.name + "\t" + this.percentage + "\t");
    }
}

public class student {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of students:");
        int n=sc.nextInt();

        info arr[]=new info[n];
        for(int i=0;i<n;i++){
            System.out.println("enter usn");
            int usn=sc.nextInt();
            System.out.println("enter name");
            String name=sc.next();
            System.out.println("enter percentage");
            double percentage=sc.nextDouble();

           // arr[i]= info(usn, name,percentage);

        }
        System.out.println("\nUSN\tName\tPercentage");
        for(int i=0;i<n;i++){
           
            arr[i].display();
        }


        sc.close();
    }
    
}
