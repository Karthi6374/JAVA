package task;

import java.awt.*;
import java.util.Scanner;

public class lasttofirst {
    static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int num= sc.nextInt();
//        int num=12345;
        int last=num%10;
        int rest=num/10;

        int digits=  (int)Math.log10(rest)+1;
        int result=last*(int)Math.pow(10,digits)+rest;
        System.out.println(result);
    }
}
