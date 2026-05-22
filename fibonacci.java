package task;

import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the numbers");
        int n= sc.nextInt();

        int a = 0, b = 1;

        for(int i=0;i<=n;i++)
        {


            int c=a+b;
            a=b;
            b=c;



            System.out.println(c);


        }
    }
}
