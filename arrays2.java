public class arrays2 {
    String name;
    int age;
    arrays2(String name,int age){
        this.name=name;
        this.age=age;
    }
    public static void main(String args[]){
    arrays2[] arr=new arrays2[2];
    arr[0]=new arrays2("bhaskar",20);
    arr[1]=new arrays2("balu",22);

    for(int i=0;i<arr.length;i++){
        System.out.println(i+" "+arr[i].name+arr[i].age) ;  
     }
    }}
