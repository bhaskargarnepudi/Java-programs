public class main6 {
    static double   circle(int r){
        return 3.14*r*r;
    }
    static double cube(int a){
        return 6*a*a;
    }
    static double triangle(int a,int b){
        return 0.5*a*b;
    }
    public static void main(String args[]){
        System.out.println("Area of circle"+circle(5));
        System.out.println("Area of cube"+cube(5));
        System.out.println("Area of triangle"+triangle(5,10));
    }
}
