class Student{
    int id;
    String name;
    
    Student(int n, String s){       //?Made a constructor
        id=n;
        name=s;
    }
}
    public class ddd {
        public static void main(String[] args) {
            Student s[]= new Student[2];
            s[0]= new Student(3,"hy");           //!This line is important     //!Dubara new operator ka prayog
            
            System.out.println(s[0].id + " " + s[0].name);

        }
}
