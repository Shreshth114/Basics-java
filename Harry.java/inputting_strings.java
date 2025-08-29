import java.util.Scanner;

public class inputting_strings {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the text");
        String message= input.nextLine(); 
        System.out.println(message);
       
       input.close();
    
        
    }
}

