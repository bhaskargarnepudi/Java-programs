import java.util.Scanner;
class InvalidMarksException extends Exception{
    InvalidMarksException(String msg){
    super(msg);}
}
public class excep {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks");
        int marks=sc.nextInt();

        try{
            if(marks<0||marks>100){
                throw new InvalidMarksException("Invalid marks");
            }
            else{
                System.out.println(marks);
            }

        }
        catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
    }
    
}
