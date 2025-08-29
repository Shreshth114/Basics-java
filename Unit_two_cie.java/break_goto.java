public class break_goto {
    public static void main(String args[]) {
        boolean t = true;
        first: {
            second: {
                third: {
                    System.out.println("Before the break.");
                    if (t) 
                        break second; // break out of second block
                    System.out.println("The Third Block");
                }
                System.out.println("The Second Block");
            }
            System.out.println("This is after second block.");
        }
        System.out.println("The number of argumets is" + args.length);
    }
}