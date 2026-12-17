public class person {
    String name;
    int age;
    person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(name+age);
    }
    class student extends person{
        int rollno,marks;
        student(String name, int age, int rollno, int marks) {
            super(name, age);
            this.rollno = rollno;
            this.marks = marks;
        }
        void display1(){
            System.out.println(name+age+rollno+marks);
        }
        class studentt{
            public static void main(String args[]){
                student s=new student("John",20,101,90);
                s.display1();
            }
        }
    }
}
