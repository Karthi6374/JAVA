package task;
import java.util.Scanner;
public class greatestnnum {

    static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
        System.out.println("enter first  number");
        int a=sc.nextInt();
        System.out.println("enter second number");
        int b=sc.nextInt();
        System.out.println("enter third number");
        int c=sc.nextInt();

        if (a>=b && b>=c){
            System.out.println("greatest number is:" +a);

        }else if( b>=a && b>=c){
            System.out.println("greatest number is:"+b);

        }
        else{
            System.out.println("greatest number is:"+c);
        }
        }
    }




