//call by value

/*
class Test {
void fun(int i, int j){
            i*=2;
            j/=2;
}
}
class bbb{
    public static void main(String args[])
    { 
Test ob=new Test(); 
int a= 15, b = 20;

System.out.println("a and b before call: " +a+ " " + b);
ob.fun(a, b);
System.out.println("a and b after call: " + a+ " " + b);

}
}
*/
class demo{
    int a,b;
    demo(int x,int y){
        a=x;
        b=y;
    }
    void change(demo obj){
        obj.a= obj.a + 2;                   //remember to write obj.a and not just a= a+2( it would consider 'a' as a loal variable which is not there)
        obj.b= obj.b - 2;                   //treat obj as a variable name for this block. obj is a refernce for the object being passed
    }
}
class bbb{
    public static void main(String[] args) {
        demo obj2= new demo(2,4);
        System.out.println("before " + obj2.a + obj2.b);
        obj2.change(obj2);                                   //passed object as a parameter
        System.out.println("after " + obj2.a + obj2.b);

    }
}