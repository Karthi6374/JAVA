package functions;

import java.util.Scanner;

public class maxofthree {
    public  void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n1= sc.nextInt();
        int n2= sc.nextInt();
        int n3= sc.nextInt();

     int result=findMax(n1,n2,n3);
        System.out.println("the  greatest num is:"+result);
    }

        int findMax ( int a, int b, int c){
            return a > b ? (a > c ? a : c) : (b > c ? b : c);

    }
}
