import java.util.Scanner;
public class product {
    int pid;
    String name;
    int quantity;
    int price;
    

product(int pid,String name,int quantity,int price){
    this.pid=pid;
    this.name=name;
    this.quantity=quantity;
    this.price=price;
}
void display(){
    System.out.println(pid+" "+name+" "+quantity+" "+price);
    System.out.println("Total price is: "+(quantity*price));


}
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    
    System.out.println("Enter the number of products");
    int n=sc.nextInt();
    double bill=0;
    for(int i=0;i<=n;i++){
        int pid=sc.nextInt();
        String name=sc.next();
        int quantity=sc.nextInt();
        int price=sc.nextInt();
        product p=new product(pid, name, quantity, price);
        p.display();
        bill+=quantity*price;
        System.out.println("Total bill is"+bill);

    }
}
}