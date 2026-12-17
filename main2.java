public class main2{
    int a;
    String name;
    static int b;
    main2(int a,String name){
        this.a=a;
        this.name=name;
        System.out.println("a"+" "+ a);
        System.out.println("name:"+name);
    }
    void meth(int a,int b){
        System.out.println("a"+a);
        System.out.println("b"+b);
    }
    public static void main(String[] args) {
        main2 obj=new main2(10,"bhaskar");
        obj.meth(10,20);
            System.out.println("b"+b);
            System.out.println(main2.b);
    }
}
