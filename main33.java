public class main33 {
    public static<T> void concate(T a,T b){
        System.out.println(a+" "+b);
    }
    public static<T extends Number> double add(T a,T b){
        return a.doubleValue()+b.doubleValue();



    }
    public static void main(String[] args) {
        System.out.println("Addition"+add(10,20));
        System.out.println("Addition"+add(20.22,33.333));
        System.out.println("concate");
        concate("java ","madam");
    }
}
