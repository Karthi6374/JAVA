package task;

import java.util.Scanner;

public class day {
    static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number  1 to 7");
        int n = sc.nextInt();

        if (n == 1) {
            System.out.println("MONDAY");
        } else if (n == 2) {
            System.out.println("TUESDAY");
        } else if (n == 3) {
            System.out.println("WEDNESDAY");
        } else if (n == 4) {
            System.out.println("THURSDAY");
        } else if (n == 5) {
            System.out.println("FRIDAY");
        } else if (n == 6) {
            System.out.println("SATURDAY");
        } else if (n == 7) {
            System.out.println("SUNDAY");
        } else {
            System.out.println("number is invalid");
        }
    }

}
