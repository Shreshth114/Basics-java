public class pallindrome {
    public static void main(String[] args) {
        int n=131,res;
       int rev=n;
       int s=0;
        while(n>0){
            res=n%10;
            s=(s*10)+rev;
            n=n/10;
        }
    
       // System.out.println(d);
        if(rev==s) System.out.println("It is a pallindrome");
        else System.out.println("Not a pallindrome");
    }
}
