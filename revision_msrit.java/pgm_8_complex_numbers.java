class complex{
int real;
int imag;

public void copy(int r,int i){
    this.real=r;
    this.imag=i;
}
public void display(){
    System.out.println(this.real + "+" + this.imag + "i" );
}

public void add(complex n1, complex n2){
    complex res= new complex();
    res.real= n1.real + n2.real;
    res.imag= n1.imag + n2.imag;
    System.out.print(res.real+ "+" + res.imag + "i");
}
}
public class pgm_8_complex_numbers {
    public static void main(String[] args) {
        complex c1= new complex();
        complex c2= new complex();
        c1.copy(2,3);
        System.out.println("the first complex no. is");
        c1.display();
        c2.copy(4,1);
        System.out.println("the second complex no. is");
        c2.display();

        complex c3= new complex();
        System.out.println("addition of both is ");
        c3.add(c1,c2);
        

    }
}
