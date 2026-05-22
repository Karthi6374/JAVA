package task;

import java.util.Scanner;


public class largestnum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();

        int maxdigit=0;
        while (n>0){
            int dig=n%10;
            if(dig>maxdigit){
                maxdigit=dig;
            }
            n=n/10;
        }
        System.out.println("greatest digit in the number is:"+""+maxdigit );
    }
}
