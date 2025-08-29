public class ComplexNumber {   
    int real, imag;   
    public ComplexNumber(int r, int i) {   
      this.real = r;   
      this.imag = i;   
  }   
  //Display the complex number in the form of (a + bi)   
  public void showC() {   
      System.out.println("(" + this.real + " + " +"i"+ this.imag + ")");   
  }   
  // Addition of two complex numbers   
  public static ComplexNumber add(ComplexNumber n1, 
ComplexNumber n2) {   
        // Creating a new variable to store the result   
      ComplexNumber res = new ComplexNumber(0, 0);   
        res.real = n1.real + n2.real;   
        res.imag = n1.imag + n2.imag;   
        return res;   
  }   
public static void main(String args[]) {   
      ComplexNumber c1 = new ComplexNumber(4, 5);   
      ComplexNumber c2 = new ComplexNumber(10, 5);   
 
      // Printing  
      System.out.println("First Complex number: ");   
      c1.showC();   
      System.out.println("Second Complex number: ");   
      c2.showC();   
 
      // Calling add() to perform addition   
      ComplexNumber res = add (c1, c2);   
 
      // Displaying the addition   
      System.out.print("\nAddition is :");   
      res.showC();   
  }   
}   


