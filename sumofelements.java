package Array;

public class sumofelements {
    static void main(String[] args) {
        int[]array={10,20,30,60};
        System.out.println("The elements length is:"+array.length);
        int sum=0;
    for (int num:array){
        sum+=num;
    }
        System.out.println("The sum of the elements are:"+sum);
    }

}
