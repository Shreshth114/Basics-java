//?Program to add print two complex numbers using class

import java.util.Scanner;          //!Remember to always put on top of program
class complex{
    int real;
    int imag;

    void copy(int a,int b){
        real=a;
        imag=b;
    }
    
    void show(){
        System.out.println("The first complex number is  " + real + "+" + imag + "i"  );
    }

}
public class _8_part1_complex_numbers { 
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        complex c1=new complex();
        c1.copy(4,5);            //!No need to take input, directly initialise
        c1.show();
        complex c2=new complex();
        c2.copy(5,8);
        c2.show();
        sc.close();
    }
}