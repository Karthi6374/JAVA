package HashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class iterateOverMap {
    static void main(String[] args) {
        LinkedHashMap<String,String>map=new LinkedHashMap<>();
        map.put("india","new delhi");
        map.put("USA","wasington");
        map.put("japan","Tokyo");


       for(Map.Entry<String,String>entry:map.entrySet()){
           System.out.println("country:"+entry.getKey());
           System.out.println("capital:"+entry.getValue());

       }
    }


}
