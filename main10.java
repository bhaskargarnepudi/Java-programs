import java.util.*;
public class main10 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (Character.isLetter(ch)) {
                if("aeiouAEIOU".indexOf(ch)!=-1){
                    System.out.println(ch+" is a vowel");
                }
                else{
                    System.out.println(ch+" is a consonant");
                }
                
            }
            else if(Character.isDigit(ch)){
                System.out.println(ch+" is a digit");
            }
            else 
            else{
                System.out.println(ch+" is a special character");
            }
        }
}
