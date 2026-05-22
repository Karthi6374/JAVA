package training;

import java.util.*;

public class Hashmaps{
    public static void main(String[] args) {
        HashMap<Integer,String> fruits=new HashMap();
        fruits.put(1,"Apple");
        fruits.put(2,"Banana");
        fruits.put(3,"Cherry");
        fruits.put(4,"Grape");

        System.out.println(fruits);

        LinkedHashMap<String,Object> user=new LinkedHashMap<>();
        user.put("name","Virat");
        user.put("age",40);
        user.put("role","Player");
        user.put("place","Mumbai");
        user.put("salary","10000");
        System.out.println(user);


        System.out.println(user.containsValue("Virat"));
        System.out.println(user.containsKey("name"));
        System.out.println(user.get("name"));
        System.out.println(user.get("email"));
        System.out.println(user.keySet());
        System.out.println(user.values());
        System.out.println(user.reversed());
        user.putFirst("email","virat@gmail.com");
        user.putLast("phone",9087654321L);
        System.out.println(user);
        HashMap addr=new HashMap();
        addr.putAll(Map.of("state","TN","country","India","zipcode",665543));

        System.out.println(user);

        user.put("address",addr);
        System.out.println(user);
        System.out.println(user.get("address"));

        user.put("marks", Arrays.asList(100,90,78,95,89));
        System.out.println(user);
//        Object arr= (int[]) user.get("marks");
//        System.out.println(arr);
       // String stateName= String.valueOf(user.get("address").get("state"));
      //  System.out.println(user.);

        System.out.println(user.isEmpty());
        System.out.println(user.getOrDefault("contact","No email provided"));
       // user.remove("email");
        System.out.println(user);
        user.putIfAbsent("email","virat@gmail.com");
        System.out.println(user);
        System.out.println(user.clone());
        //merge and compute
//        user.merge(String,Object);




    }


}
