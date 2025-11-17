package software.ulpgc.kata3.histogram;

import java.util.HashMap;
import java.util.Map;

public class Histogram {
    private final Map<String, Integer> frequencies = new HashMap<>();

    public void increment(String key){
        frequencies.put(key, frequencies.getOrDefault(key,0) + 1);
    }

    public Map<String, Integer> getFrequencies(){
        return frequencies;
    }

    public int size(){
        return frequencies.size();
    }
}
