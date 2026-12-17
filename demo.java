public class demo {
    static int count=0;
    final int marks=100;
    demo(){
        count++;
    }
    void display(){
        System.out.println(count);
        System.out.println(marks);
    }
    public static void main(String args[]){
        demo a=new demo();
        demo b=new demo();
        demo c=new demo();
        c.display();
    }

}
