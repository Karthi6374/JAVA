package training;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Arraylist {
    public static void main(String[] args) {


        ArrayList<Integer> arr = new ArrayList();
        System.out.println(arr);
        System.out.println(arr.size());
        System.out.println(arr.getClass());
        arr.add(10);
        arr.add(3);
        arr.add(31);
        arr.add(12);
        arr.add(7);
        System.out.println(arr);
        System.out.println(arr.size());
        System.out.println(arr.clone());
        System.out.println(arr.get(0));
        System.out.println(arr.contains(5));
       // arr.addAll(Arrays.asList(3,5,6,7,10));

        ArrayList<Integer> a1=new ArrayList();
        a1.add(5);
        a1.add(15);
        a1.add(25);
        a1.add(14);
        a1.add(16);
        a1.add(3);
        a1.add(22);
        arr.addAll(a1);
        System.out.println(arr);


        ArrayList a2=new ArrayList();
        a2.add(5);
        a2.add(15);
        a2.add(25);
        System.out.println(a1.equals(a2));

        System.out.println(arr);
        System.out.println(arr.getFirst());
        System.out.println(arr.get(0));
        System.out.println(arr.getLast());
        System.out.println(arr.get(arr.size()-1));
        System.out.println(arr.indexOf(10));
        System.out.println(arr.isEmpty());
        System.out.println(arr);
        System.out.println(arr.indexOf(3));
        System.out.println(arr.lastIndexOf(3));
        System.out.println(arr.containsAll(a1));
        arr.remove(2);
        System.out.println(arr);
        arr.removeFirst();
        System.out.println(arr);
        arr.removeLast();
        System.out.println(arr);
       // arr.removeAll(a1);
        System.out.println(arr);
        arr.removeIf((elt)->elt%5==0);
        System.out.println(arr);
      //  arr.retainAll(a1);
        System.out.println(arr);
        System.out.println(arr.subList(2,5));
        arr.set(1,22);
        System.out.println(arr);
        Object[] array1=arr.toArray();
        System.out.println(array1.length);
        Iterator itr=arr.iterator();
        System.out.println(itr);
        for (Iterator it = itr; it.hasNext(); ) {
            Object i = it.next();
            int i1=(int)i;
            if(i1>10){
                System.out.println(i1);
            }

        }



    }
}
