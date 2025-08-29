class Box{
int length;
int breadth;

Box(int l, int b){
    length=l;
    breadth=b;
    System.out.println("Paramterised constuructor called");
}
//using objects as parameters
Box(Box obj){                  //? Structure: className( className var)    //Ek type se puri class as a varibale pass kr rhe
    length=obj.length;        //? jaise mtlb Box naam ka dubara constructor bnaya jiske andar hamne likha ( Box obj) jisme Bx is class name and 
    breadth=obj.breadth;      //? obj is any varible name तो Box(int a) integer leta tha waise hi Box(class obj) ek class lega
}                             //? and jaise constructor define krne ke bad length=l likhte the waise yha length=obj.length likhte hai


}
public class copy_constructor {
    public static void main(String[] args) {
        Box b1=new Box(2,4);
        Box b2=new Box(b1);       //? CLass b1 pass kr diya
    }
    
}
