import java.util.*;
public class collectionss {

    public static void main(String[] args) {
        List<String> l=new ArrayList<>();
        l.add("Bhaskar");
        l.add("balu");
        l.add("balu");
        l.add(1,"garnepudi");
        l.set(1,"gar");
        int i=l.lastIndexOf("balu");
        System.out.println(i);
      
        //Collections.sort(l);
        //Collections.reverse(l);
        //Collections.addAll(l,"priyansh","sachin");
        System.out.println(l);
        Set<String> s=new HashSet<>();
        s.add("a");
        s.add("a");
        System.out.println(s);
        Map<Integer,String> m=new HashMap<>();
        m.put(1,"bhaskar");
System.out.println(m);

    }
}
