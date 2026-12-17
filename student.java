class student{
    int age;
    String name;
     student(int age,String name){
        this.age=age;
        this.name=name;
    }
    int bhaskar[];
    int bhaskar[]={10,20,30,40};
    
    for(int i=0;i<bhaskar.length;i++){
        System.out.println(bhaskar);
    }
    public static void main(String args[]){
    student[] arr=new student[3];
    arr[0]=new student(1,"bhaskar");
    arr[1]=new student(2,"john");
    arr[2]=new student(3,"jane");
    for(int i=0;i<arr.length;i++){
        System.out.println(arr[i].age+arr[i].name);
    }
}}