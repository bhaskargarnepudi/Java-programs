import java.util.Scanner;
class Operation{
    static int largest(int a,int b,int c){
    return Math.max(a,Math.max(b,c));
}
static int smallest(int a,int b,int c){
    return Math.min(a,Math.min(b,c));
}
static int sum(int a,int b,int c){
    return a+b+c;
}
static double  average(int a,int b,int c){
    return (a+b+c)/3.0;
}
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the three Numbers");
    int a=sc.nextInt();
    int b=sc.nextInt();
    int c=sc.nextInt();
    System.out.println("Enter your choice");
    int choice=sc.nextInt();
    switch(choice){
        case 1:
            System.out.println("Largest Numbe is:"+largest(a,b,c));
            break;
        case 2:
            System.out.println("Smallest Number is:"+smallest(a,b,c));
            break;
        case 3:
            System.out.println("Sum is:"+sum(a,b,c));
            break;
        case 4:
            System.out.println("Average is:"+average(a,b,c));
            break;
        default:
            System.out.println("Invalid choice");
    }
}
}