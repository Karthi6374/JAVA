package Array;

public class maxmin {
    static void main(String[] args) {
        int[] numbers={10,7,8,17,-1,4};
        int min=0;
        int max=0;

        for(int i=1;i<numbers.length;i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            } else if (numbers[i] < min) {
                min = numbers[i];

            }
        }
            System.out.println("The maximum number is:"+max);
            System.out.println("The minimum number is:"+min);

    }
}
