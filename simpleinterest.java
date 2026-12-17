import java .util.Scanner;
public class simpleinterest {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the amount ");
        double amount=sc.nextDouble();
        System.out.println("Enter the interest rate");
        double interest=sc.nextDouble();
        System.out.println("ENter the time period in months");
        double time=sc.nextDouble();
        double simpleinterest=(amount*interest+time)/100;
        System.out.println(simpleinterest);
        
    }
}
