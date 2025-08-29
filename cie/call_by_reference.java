//!Also, Objects in Java are passed by reference, meaning modifications affect the original object.

class Test {
    int a, b;

    Test(int i, int j) {
        a = i;
        b = j;
    }

    // Method that modifies object values (Call by Reference)
    void fun(Test obj) {                                                  
        obj.a *= 2;  // Doubles the value of 'a'
        obj.b /= 2;  // Halves the value of 'b'
    }
}

class call_by_reference {
    public static void main(String args[]) {
        Test ob = new Test(15, 20);

        System.out.println("ob.a and ob.b before call: " + ob.a + " " + ob.b);

        ob.fun(ob);  // Passing object reference

        System.out.println("ob.a and ob.b after call: " + ob.a + " " + ob.b);
    }
}
