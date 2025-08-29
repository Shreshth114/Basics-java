import java.util.Scanner;
public class mutltiply_matrices {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int row,col;
        System.out.println("Enter rows");
         row=sc.nextInt();
         col=sc.nextInt();
         int mat1[][]= new int[row][col];
         int mat2[][]= new int[row][col];
         int res[][]= new int[row][col];


         System.out.println("Enter elements for matrix 1");
         for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                mat1[i][j]= sc.nextInt();
                
            }
         }
         System.out.println("MAtrix 2");
         for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                mat2[i][j]= sc.nextInt();
                
            }
         }
        
         for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                res[i][j]=0;
                for(int k=0;k<col;k++){
                    res[i][j]+= mat1[i][k] * mat2[k][j]; 
                }
                
            }
         }
         for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(res[i][j] + " ");

            }
        System.out.println( );
    }
         


        sc.close();
    }
    
}
