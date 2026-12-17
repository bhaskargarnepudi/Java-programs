abstract class saving1{
    abstract void deposit(int amount);
    abstract void withdraw(int amount);

}
public class saving extends saving1 {
    int balance=1000;
    void deposit(int amount){
        balance+=amount;
        System.out.println("Balance after deposit: "+balance);
    }
    void withdraw(int amount){
        balance-=amount;
        System.out.println("Balance after withdraw: "+balance);
    }
    public static void main(String args[]){
        saving s=new saving();
        s.deposit(23456);
        s.withdraw(3456);
    }

    
}
