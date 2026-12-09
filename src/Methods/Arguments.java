package Methods;

public class Arguments {
    public static void max(int a, int b, int c){ // parameter
        if(a>=b && a>=c) System.out.println(a);
        else if(b>=a && b>=c) System.out.println(b);
        else System.out.println(c);
       // System.out.println(a+b+c);
    }
    public static void main(String [] args) {
      max(4,4,4); // argument
        //   sum(5,8,-2);
    }
}
