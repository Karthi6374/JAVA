package HashMap;

import java.util.LinkedHashMap;

public class remove {
    static void main(String[] args) {
        LinkedHashMap<String,Object>user=new LinkedHashMap<>();
        user.put("name","karthi");
        user.put("age","21");
        user.put("grade","O");
        System.out.println("before:"+user);

        user.putIfAbsent("email","karthy6374@gmail.com");
        System.out.println("after:"+user);

    }
}
