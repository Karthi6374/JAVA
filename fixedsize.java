package Array;

import java.util.Scanner;

public class fixedsize {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter elements:" );
        int n1= sc.nextInt();
        int n2= sc.nextInt();
        int n3= sc.nextInt();
        int n4= sc.nextInt();
        int n5= sc.nextInt();

        int[] a= new int[5];
        System.out.println(a);
        System.out.println(a.length);
        for(int i=0;i<a.length;i++){
            a[i]=n1;
            System.out.println(a[i]);
        }


    }

}
