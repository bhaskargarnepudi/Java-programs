public class handling {
   
    public static void age(int age){
        if(age<=18){
            throw new IllegalArgumentException("age must be 18 or above");
        }
        else{
                System.out.println("welcome to vote");
            }
        }

    
     public static void main(String args[]){
        age(9);
    }
}
