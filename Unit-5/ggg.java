//Describe the abstract class called shape, which has three 
//subclasses  say  triangle,  rectangle  and  circle.  Define  one  method 
//area()  in  abstract  class  and  override  this  area()  in  these  three 
//subclasses to calculate areas of triangle, rectangle and circle.

abstract class shape{
    int b,h,r;
    abstract int area();
}

class triangle extends shape{
    triangle(int x,int y){
        b=x;
        h=y;
    }

    int area(){
        return (b *h)/2 ;
    }
}




public class ggg{
    public static void main(String args[]) { 
       
    } 
} 