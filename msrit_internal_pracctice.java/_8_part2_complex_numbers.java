           //?Program to add print two complex numbers using class and then add both of them and print both of them

import java.util.Scanner;          //!Remember to always put on top of program
class complex{
    int real;
    int imag;

    void copy(int a,int b){
        real=a;
        imag=b;
    }
    void show(){
        System.out.println("The complex number is  " + real + "+" + imag + "i"  );
    }

//method to add two complex no.
    void add( complex n1 , complex n2){        //!put same name as class name, like "complex" n1... not any other name
        // complex res= new complex();                   //defined another object called res in method add
        // res.real= n1.real + n2.real;
        // res.imag=n1.imag + n2.imag;
        // System.out.println("Addition of both is " + res.real + "+" + res.imag + "i" );
        int a=n1.real + n2.real;
        int b=n1.imag + n2.imag;
        System.out.println(a + " " + "+" +b + "i");
    }
    }
public class _8_part2_complex_numbers { 
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        complex c1=new complex();
        c1.copy(4,5);            //!No need to take input, directly initialise
        c1.show();
        complex c2=new complex();
        c2.copy(5,8);
        c2.show();

        complex c3=new complex();
        c3.add(c1,c2);                    //!Passed objects as arguments in the methods

        sc.close();


    }
}