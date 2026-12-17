import java.util.Scanner;
public class twodarrays {
    public static void main(String args[]){
        int arr[][]=new int[2][2];
        System.out.println("Enter the elments od an array");
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                arr[i][j]=sc.nextInt();
                System.out.print(arr[i][j]+"");
            }
            System.out.println();
        }
        
        int a[][]={{1,2,3},{4,5,6},{7,8,9}};
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print((char)(64+a[i][j])+" ");
            }
            System.out.println();
        }
    
    }
}
