import java.io.*;
public class fil {
    public static void main(String args[])throws IOException{
         BufferedWriter f=new BufferedWriter(new FileWriter("mytxt.txt", true));
         f.write("hello bhaskar");
         f.close();
         BufferedReader f1=new BufferedReader(new FileReader("mytxt.txt"));
         String ch;
         while((ch=f1.readLine())!=null){
            System.out.print(ch);
         }
         f1.close();
    }
        
        }
        

    

