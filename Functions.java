package training;

public class Functions {
    public static void main(String[] args) {
        f2();
        f1();
        System.out.println("Main function");
        sum(10,5);
        sum(20,2);
        sum(5.5,9);

       System.out.println(greet());
        System.out.println(boo());
        boolean b=boo();
        System.out.println(b);

    }

    static void f1(){
        System.out.println("Function 1");
        f2();
    }

    static void f2(){
        System.out.println("Function 2");
    }

    static void sum(int a,int b){
        int c=a+b;
        System.out.println(c);

    }

    static void sum(double c,int d){
        System.out.println(c+d);
    }


    static String greet(){
      //  System.out.println("Hello everyone!!!");
        return "Hello Everyone!!!";
    }

    static boolean boo(){
        return true;
    }





}
