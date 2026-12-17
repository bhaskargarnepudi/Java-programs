public class arrays3 {
    public static void main(String args[]){
        int[] a={10,20,30,40,50};
        sum(a);
    }
        public static void sum(int[] a){
            int sum=0;
            for(int i=0;i<a.length;i++){
                sum+=a[i];
            }
            System.out.println("Sum: " + sum);
        }
    }

