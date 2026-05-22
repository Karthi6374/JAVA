package task;

public class oddcube {
    static void main(String[] args) {
        int oddcubesum = 0;
        for (int i = 0; i < 30; i+=2) {
            if (i % 2 != 0) {
                oddcubesum += Math.pow(i, 3);
            }
        }
        System.out.println(oddcubesum);
//
    }
}
