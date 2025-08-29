import java.util.Scanner;
public class _1_operators {

    static void relational(int a, int b){
        System.out.println(a + ">" + b + "is " + (a>b));
        System.out.println(a + "<" + b + "is " + (a<b));
        System.out.println(a + ">=" + b + "is " + (a>=b));
        System.out.println(a + "<=" + b + "is " + (a<=b));
        System.out.println(a + "==" + b + "is " + (a==b));
        System.out.println(a + "!=" + b + "is " + (a!=b));

    }

    static void arithmetic(int a, int b){
        // + - / * %
    }

    static void bitwise(int a, int b){
        System.out.println(a + "&" + b + "is "+ (a&b));
        System.out.println(a + "|" + b + "is"+ (a|b));
        System.out.println(a + "^" + b + "is "+ (a^b));
        System.out.println(a + "<<2" + b + "is "+ (a<<b));
        System.out.println(a + ">>2" + b + "is "+ (a>>b));
        System.out.println(a + "~" + b + "is "+ (~b));  //!Remember not (a~b)!! only (~b)

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a,b;
        System.out.println("Enter the value of a and b");
        a=sc.nextInt();
        b=sc.nextInt();
       relational(a, b);
        bitwise(a, b);
       sc.close();
    }
}
