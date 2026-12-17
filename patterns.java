public class patterns {
    public static void main(String[] args) {
        int n=5;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print((char)('a'+j+(i+1)));
            }
            System.out.println();
        }
    
    }
}
