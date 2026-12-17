
import java.io.*;

public class streams {
    public static void main(String args[])throws IOException{
        FileOutputStream f1=new FileOutputStream("mytxt.txt",true);
        String s="bhaskar garnepudi";
        byte[] b =s.getBytes();
        System.out.println(b);
        
        FileInputStream f=new FileInputStream("mytxt.txt");
        int ch;
        while((ch=f.read())!=-1){
            System.out.print(ch+" ");
        }
        f.close();
    }
}
