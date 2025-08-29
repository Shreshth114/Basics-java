class Box{
    //double width,length,breadth;

    double volume(double w,double l,double b){
        // width=w;
        // length=l;
        // breadth=b;
        return (w*l*b);
    }
}
public class aaa {
    public static void main(String[] args) {
        Box b1=new Box();
        double res=b1.volume(2,4,6);
        System.out.println("THe volume is " + res);
    }
}
