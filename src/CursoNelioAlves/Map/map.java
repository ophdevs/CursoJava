package CursoNelioAlves.Map;

import java.util.Map;
import java.util.TreeMap;

public class map {
    public static void main(String[] args) {
        Map<String, String> login = new TreeMap<>();
        login.put("email", "phzl@gmail.com");
        login.put("numero", "11 97654-3467");

        for (String key : login.keySet()){
            System.out.println(key + ": " + login.get(key));
        }


    }
}
