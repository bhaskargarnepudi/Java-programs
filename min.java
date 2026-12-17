public class min {
    public static void main(String args[]){
        int[] numbers={1,2,3,4,5,6,};
int count=0;
        
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]%2==0){
                System.out.println("Even numbers:"+numbers[i]);
                count++;
                
            }
                    }
        System.out.println("Even value is"+count);
    }
}
