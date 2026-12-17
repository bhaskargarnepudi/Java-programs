

import java.util.ArrayList;

public class dup {
    public static void main(String[] args) {
        ArrayList<Integer> numbers=new ArrayList<>(); {
            numbers.add(2);
            numbers.add(3);
            numbers.add(2);
            numbers.add(3);
            int val=3;
            for(int i=0;i<numbers.size();i++){
               
                if(numbers.get(i)==val){
                  numbers.remove(i);
                  i--;

                
            }

            }
            System.out.println(numbers);

        }
            
        }
    }

