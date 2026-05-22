package training;

public class FixedArray {
    static void main(String[] args) {


        int[] arr = {5, 3, 7, 9, 1};
        int[] a = {5, 3, 7, 9, 1};
        String[] arr1 = {"Apple", "Banana", "Mango"};
        int[] arr2 = new int[5];
        System.out.println(arr2);
        System.out.println(arr2.length);
        arr2[0]=4;
        arr2[1]=14;
        //arr2[2]=23;
        arr2[3]=7;
        arr2[4]=9;
        for(int x:arr2){
            System.out.println(x);
        }
        System.out.println(arr1.clone());

        System.out.println(arr);
        System.out.println(a);



    }
}

