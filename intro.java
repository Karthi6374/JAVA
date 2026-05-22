package training;

public class intro {

    static void main(String[] args) {

        byte a=120;
        System.out.println(a);

        System.out.println(Byte.MAX_VALUE);

        System.out.println(Short.MAX_VALUE);

        short b=1235;
        System.out.println(b);

        int c=444444444;
        System.out.println(c);

        System.out.println(Integer.MAX_VALUE);

        long d=1233333322;

        //decimal numbers
        float weight=2.34f;
        System.out.println(weight);

        double weight2=2.34;
        System.out.println(weight2);


        char initial='b';
        System.out.println(initial);


        String word="ball";
        System.out.println(word);



    }
}


//rules to naming a variables
//1. we should not use reseverd keywords(class, float, int...)
//2. we should not start with numbers, special characters except (_ and $) eg, _name, name, Name, $name)
//3. we should leave a space, camelCase =>firstName
//4. always provide some resonable name
//5. we should not declare a variable with same name
//6. while declaring a variable mention datatype too
