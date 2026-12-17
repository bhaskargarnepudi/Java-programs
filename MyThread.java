public class MyThread implements Runnable{
    public void run(){
        for(int i=0;i<=50;i++){
            System.out.print(" "+i);
        }
    }
    public static void main(String args[]){
        MyThread obj=new MyThread();
        Thread t=new Thread(obj);
        t.start();
    }
}
