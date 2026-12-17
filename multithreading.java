public class multithreading extends Thread{
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println(i);
            try{
                Thread.sleep(100);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
        
    }
    void run1(){
        for(int i=0;i<10;i++){
            System.out.println(i);
            try{
                Thread.sleep(100);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
       public static void main(String[] args) {
        multithreading obj=new multithreading();
        multithreading obj1=new multithreading();

        System.out.println(obj.isAlive());
        obj.start();
        obj1.run1();
      
        System.out.println(obj.isAlive());
    }

}
