package task;

import java.util.Scanner;

public class electricitybill {
    static void main(String[] args) {
        Scanner name=new Scanner(System.in);
        System.out.println("enter total unit consumed");
        int num=name.nextInt();
        double bill=0;

        if(num<=100){
            bill=num*5;
        } else if (num>=100) {
            bill=(100*5)+(num-100)*7;
        }else
            bill=(100*5)+(100*7)+(num-200)*10;
        System.out.println("total electicity used="+bill);
    }
}
