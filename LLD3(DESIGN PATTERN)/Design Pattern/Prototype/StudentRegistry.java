package Prototype;

import java.util.HashMap;
import java.util.Map;


public class StudentRegistry {

    private Map<String,Student> map;

    StudentRegistry(){
        map=new HashMap<>();
    }

    void register(String key,Student register){
        map.put(key,register);
    }

    Student get(String key){
        return map.get(key);
    }

}
