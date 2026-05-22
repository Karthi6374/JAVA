package task;

import java.util.Scanner;

public class salary {
    static void main(String[] args) {
        Scanner eman=new Scanner(System.in);
        System.out.println("enter salary");
        double salary= eman.nextDouble();
        double tax=0;

        if(salary<5000){
            tax=0;
        } else if (salary<=10000) {
            tax=salary*0.10;
        } else if (salary<=20000) {
            tax=salary*0.20;
        } else  {
            tax=salary*0.30;
        }
        System.out.println("tax amount="+tax);
        System.out.println("after tax="+(salary-tax));

    }
}

