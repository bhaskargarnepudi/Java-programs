import java.util.*;
public class lists {
    public static void main(String args[]){
        List<String> list=new ArrayList<>();
        list.add("Hello");
        list.add("World");
        List<String> list1=new ArrayList<>();
        list1.add("Hello");
        list.addAll(list1);
        System.out.println(list);

    }
}
