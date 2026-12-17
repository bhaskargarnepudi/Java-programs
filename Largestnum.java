import java.util.Scanner;
class Largestnum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        System.out.println("Enter  a value");
        a=sc.nextInt();
        System.out.println("Enter b value");
        b=sc.nextInt();
        System.out.println("Enter c value");
        c=sc.nextInt();
        if (a<=b&&a<=c){
            System.out.println("a is small");}
        else if(b<=c&&b<=a){
                System.out.println("b is small");}
        else{
    System.out.println("c is smalll");
}                
            
        
    }
}