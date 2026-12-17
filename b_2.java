public class b_2<T> {
    T value;
    b_2(T value){
        this.value=value;
    }
    void display(){
        System.out.println(value);
    }
   public static void main(String args[]){
    b_2<String> b=new <String> b_2("Hello");
    b_2<Integer> b1=new <Integer> b_2(10);
    b.display();
   }
}