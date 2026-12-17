import java.util.Scanner;
interface Transcation {
    void checkbalance();
}
abstract class Bank{
    String name;
    double balance;
    void deposit(double amount){
        balance+=amount;
    }
    abstract void withdraw(double amount);
}
class SavingAccount extends Bank implements Transcation{
    public void checkbalance(){
        System.out.println("Balance is:"+balance);
    }
    public void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
            System.out.println("Withdrawal amount is"+amount);
            System.out.println("remaing After withdraw"+balance);
        }
        else{
            System.out.println("Insufficient balance");
        }
    }}
    class CurrentAccount extends Bank implements Transcation{
        public void checkbalance(){
            System.out.println("Balance is"+balance);
        }
        public void withdraw(double amount){
            if(balance-amount>=500){
                balance-=amount;
                System.out.println("Withdrawal amount"+amount);
            }
            else{
                System.out.println("Maintain sufficient balance");
            }
        }
}
public class Bankproject{
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    SavingAccount sav=new SavingAccount();
    System.out.println("---savings Account---");
    System.out.print("Enter tha Accountholdername");
    String name=sc.nextLine();
    sav.deposit(1000);
    System.out.println("After deposit");
    sav.checkbalance();
    System.out.print("Enter amount to withdraw");
    double amount=sc.nextDouble();
    sav.withdraw(amount);
    CurrentAccount cur=new CurrentAccount();
    System.out.println("\n ---current Account-- ");
    System.out.print("Accountholdername:"+name);
     name="Bhaskar";
     System.out.println("Deposit money"+amount);
     amount=10000;
    cur.deposit(2000);
    cur.checkbalance();
    cur.withdraw(200);
    cur.checkbalance();
}
}

    





