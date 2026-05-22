package task;

import java.util.Scanner;

public class LCMandHCF {
    static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        int a= sc.nextInt();
        System.out.println("enter second number");
        int b= sc.nextInt();

        int HCF=1;
        for (int i=1;i<=a && i<=b;i++){
            if(a%i==0&&b%i==0){
                HCF=i;
            }
        }
        int LCM=(a*b)/HCF;
        System.out.println("HCF "+HCF);
        System.out.println("LCM "+LCM);
    }

}
