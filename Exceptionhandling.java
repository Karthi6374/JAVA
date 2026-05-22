package training;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exceptionhandling {
    static void main(String[] args) {
        try {
            System.out.println("Exception Handling");

            int a = 10;
            int b = 2;
            int c = a / b;
            System.out.println(c);

            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the number 1");
            int x=sc.nextInt();
            System.out.println("Enter the number 2");
            int y=sc.nextInt();
            System.out.println(x+y);

        }
        catch(Exception ex){
            System.out.println(ex);

        }
        try{
            int[] arr={1,2,3,4};
            System.out.println(arr[5]);
        }
        catch (Exception ex){
            System.out.println(ex);
        }


        finally{
            System.out.println("Finally block....");
            System.out.println("Completed....");
        }
    }


}



