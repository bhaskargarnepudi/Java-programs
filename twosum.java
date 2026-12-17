
import java.util.Scanner;

public class twosum {
    static int sum(int a,int b)throws Exception{
        return a+b;

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        try{
            int a=sc.nextInt();
            int b=sc.nextInt();
            System.out.println(sum(a,b));

        } catch(Exception e){
            System.out.println("Invalid input");
        }
    }
}
