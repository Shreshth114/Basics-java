import java.util.Scanner;
public class _6_largest_element_array {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of an array");
        int a=sc.nextInt();
        int arr[]=new int[a];            //!Remember this syntax
        System.out.println("Enter the elements of array");
        for(int i=0;i<a;i++){
            arr[i]=sc.nextInt();
        }
        int largest=arr[0];
        for(int i=0;i<a;i++){
            if(largest<arr[i])
            largest=arr[i];
        }
        System.out.println("The largest number is in the array is: " + largest);


                                     //!For the key element
        System.out.println("Enter the key element in array");
        int n=sc.nextInt();
        int flag=0;
        for(int i=0;i<a;i++){
                if(arr[i]==n){
                flag=1;
                break;
            }
        }

        if (flag==1) {System.out.println("Key element found");}
        else {System.out.println("Key element not found");}
            
    
        sc.close();
    }
}
