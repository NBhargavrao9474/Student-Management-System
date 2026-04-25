
import java.util.HashMap;

public class keyvalues {


public static void main(String[] args) {
    HashMap<String , String> key = new HashMap<>();
    key.put("bangkok","goa");
    boolean hasKey = key.containsKey("goa");
    System.out.println("IT CONTAINS`: "+ hasKey);
}    
}
