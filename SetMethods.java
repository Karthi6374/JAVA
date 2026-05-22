package training;

import java.util.*;

public class SetMethods {
    public static void main(String[] args) {
        Set s=new Set(){
            @Override
            public int size() {
                return 0;
            }

            @Override
            public boolean isEmpty() {
                return false;
            }

            @Override
            public boolean contains(Object o) {
                return false;
            }

            @Override
            public Iterator iterator() {
                return null;
            }

            @Override
            public Object[] toArray() {
                return new Object[0];
            }

            @Override
            public Object[] toArray(Object[] a) {
                return new Object[0];
            }

            @Override
            public boolean add(Object o) {
                return false;
            }

            @Override
            public boolean remove(Object o) {
                return false;
            }

            @Override
            public boolean containsAll(Collection c) {
                return false;
            }

            @Override
            public boolean addAll(Collection c) {
                return false;
            }

            @Override
            public boolean retainAll(Collection c) {
                return false;
            }

            @Override
            public boolean removeAll(Collection c) {
                return false;
            }

            @Override
            public void clear() {

            }
        };

        HashSet s1=new HashSet();
        System.out.println(s1);
        s1.add(2);
        s1.add(4);
        s1.add(7);
        s1.add(9);
        System.out.println(s1);
        s1.add(9);
        System.out.println(s1);
        int[] arr={4,6,2,8,7};
        ArrayList<Integer> a=new ArrayList();
        a.add(5);
        a.add(51);
        a.add(52);
        a.add(5);
        a.addAll(List.of(4,7,3,2));
        System.out.println(a);
        System.out.println(Set.of(a));




    }
}
