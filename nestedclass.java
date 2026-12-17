public class nestedclass {
    String name="bhaskar";
    class innerclass{
        int a,b;
        System.out.println(a);
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        nestedclass obj=new nestedclass();
        nestedclass.innerclass obj1=obj.new innerclass();
    }}
}
