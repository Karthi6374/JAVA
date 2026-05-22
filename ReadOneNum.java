package ExceptionHandling;

import java.util.Scanner;

public class ReadOneNum {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
        System.out.println("Enter A Number:");
        int a= sc.nextInt();
            System.out.println("entered:"+a);
    }
        catch (Exception ex){
            System.out.println("invalid value");
        }
        finally {
            System.out.println("Resource closed");
            sc.close();
        }
    }
}
