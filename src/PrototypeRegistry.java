import java.util.HashMap;
import java.util.Map;

public class PrototypeRegistry {

    private Map<String, Character> prototypes = new HashMap<>();

    public void registerPrototype(String key, Character character) {
        prototypes.put(key, character);
    }

    public Character getPrototype(String key) {
        Character prototype = prototypes.get(key);
        return prototype.clone();
    }
}
