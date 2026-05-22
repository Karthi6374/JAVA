package task;
import java.util.Scanner;
public class armstrongnum {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num=sc.nextInt();
        int originalValue=num;
        //int num=371,temp=num ,
         int sum=0;
        while(num!=0){

            int d=num%10;
            String s=String.valueOf(originalValue);
            int count=s.length();
            int d1= (int) Math.pow(d,count);
            sum+=d1;
            num/=10;
        }
        System.out.println(sum);
        if (originalValue == sum) {
            System.out.println("armstrong number");
        }
        else {
            System.out.println("not an armstrong number");
        }
    }
}
