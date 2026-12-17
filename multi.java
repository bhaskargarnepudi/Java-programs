import java.util.*;
public class multi {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Entr the number");
        int n=sc.nextInt();
        int a[] =new int[10];
        for(int i=0;i<10;i++)
            a[i]=n*(i+1);
        for(int x:a){
            System.out.println(x);
        }
    }
}
