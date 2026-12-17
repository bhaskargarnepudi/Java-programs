import java.util.Scanner;
public class cout {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        int reverse=0;
        while(n>0){
            int n2=n%10;
            reverse=reverse*10+n2;
        
            if(n==reverse){
                System.out.println("palindrome");
            }
            else {
                System.out.println("not palindrome");
            }
        }
        
    }
}
