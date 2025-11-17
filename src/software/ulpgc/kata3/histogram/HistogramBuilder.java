package software.ulpgc.kata3.histogram;

import java.util.List;
import java.util.function.Function;

public class HistogramBuilder {
    public static <T> Histogram build(List<T> items, Function<T, String> attributeSelector){
        Histogram histogram = new Histogram();

        for(T item : items){
            String key = attributeSelector.apply(item);
            histogram.increment(key);
        }
        return histogram;
    }
}
