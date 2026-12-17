public class arrays {
    public static void main(String args[]){
        int a[]={10,30,90,10};
        int largest=0;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]>a[j]){
                    largest=a[i];
                    a[i]=a[j];
                    a[j]=largest;
                    System.out.println("Larest number is:"+largest);

                }
                
            }
        }

    }
}

