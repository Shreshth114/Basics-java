import java.util.Scanner;

public class _7_multiply_matrices {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int row,col;
    System.out.println("Enter the number of rows");
    row=sc.nextInt();
    System.out.println("Enter the number of columns");
    col=sc.nextInt();
    int mat1[][]= new int[row][col];
    int mat2[][]= new int[row][col];
    int res[][]= new int[row][col];

    System.out.println("Enter the elements of matrix 1");
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
                mat1[i][j]=sc.nextInt();
                System.out.println();
        }}
        System.out.println("Enter the elements of matrix 2");

         for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
               mat2[i][j]=sc.nextInt();
               System.out.println();
    }}

    //multiplying the matrices
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
             res[i][j]=0;
            for(int k=0;k<col;k++){          //remember k is less than colums and not rows
                res[i][j]+= mat1[i][k]*mat2[k][j];            //!REMEMBER * in between is there
            }
            }}

     //printing the result
            System.out.println("The product of two matrices is:");
            for(int i=0;i<row;i++){
                for(int j=0;j<col;j++){
                    System.out.print(res[i][j]+ " ");
                }
                System.out.println();
            }
        sc.close();
    }
}
