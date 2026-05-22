package task;

public class factors {
    public static void main(String[] args) {
        for(int num=1;num<=20;num++){
            System.out.println("the factor of "+num+" are:");
            for(int i=1;i<=num;i++){
                if(num%i==0)
                System.out.println(i+" ");
            }
        }

    }
}
