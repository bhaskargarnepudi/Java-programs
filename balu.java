abstract class bhaskar{
    abstract void display(String name);
}
class balu extends bhaskar{
    @Override
    void display(String name){
        System.out.println(name);
    }
    static void check(int age){
        System.out.println(age);

    }
    
    public static void main(String args[]){
        balu obj=new balu();
        obj.display("helo");
        balu.check(20);
    }
}