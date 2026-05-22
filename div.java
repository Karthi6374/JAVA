package ExceptionHandling;

import java.util.Scanner;

public class div {
    static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number:");
        int a= sc.nextInt();
        System.out.println("enter second number:");
        int b= sc.nextInt();

        try{
            int result=a/b;
            System.out.println(result);
        }
        catch (Exception ex){
            System.out.println("invalid division");
        }
        sc.close();
    }




}
