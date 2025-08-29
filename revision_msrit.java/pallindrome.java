public class pallindrome{
    public static void main(String[] args) {
        int n=121;
        int s=0,rev,res=n;
        // while(n>0){
        //     rev=n%10;
        //     s= s*10 + rev;
        //     n/=10;
        // }

                            //!OR
        do{
            rev=n%10;
            s= s*10 + rev;
            n/=10;
        }while(n>0);

        if(res==s) System.out.println("It is a pallindrome");
        else System.out.println("Not a pallindrome");
    }
}
