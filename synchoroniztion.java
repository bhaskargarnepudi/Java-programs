public class synchoroniztion {
    
    private int  balance=10000;
    public  synchronized  void withdraw(int amount){
        if(amount>=balance){
            balance-=amount;
            System.out.println("withdrwal of amount"+amount+"is sucessful");
        }
        else{
            System.out.println("Insufficent balance");
        }
    } 
    public static void main(String args[]){
        synchoroniztion obj=new synchoroniztion();
        obj.withdraw(123);

}
}