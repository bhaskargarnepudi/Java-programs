import java.util.*;
public class main7 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
System.out.println("Enter the elements of array");
for(int i=0;i<5;i++)
    arr[i]=sc.nextInt();
    System.out.println("Enter the key value");
    int key=sc.nextInt();
    int l=0,high=4,mid=0,flag=0;
    while(i<=high){
        mid=(l+high)/2;
        if(arr[mid]==key){
            System.out.println("Element found at index"+mid+1);
            flag=1;
            break;
        }
    }

    
}
