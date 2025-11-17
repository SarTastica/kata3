package software.ulpgc.kata3;

import software.ulpgc.kata3.histogram.Histogram;
import software.ulpgc.kata3.histogram.HistogramBuilder;
import software.ulpgc.kata3.io.FileTitleLoader;
import software.ulpgc.kata3.io.TitleLoader;
import software.ulpgc.kata3.io.TsvTitleDeserializer;
import software.ulpgc.kata3.model.Title;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "/.title.basics.tsv";
        TitleLoader loader = new FileTitleLoader(filePath, new TsvTitleDeserializer());
        List<Title> titles = loader.loadTitles();

        Histogram histogram = HistogramBuilder.build(titles, Title::getName);

        System.out.println("Total de valores únicos: " + histogram.size());
        System.out.println("\nHistograma generado:");

        histogram.getFrequencies().forEach(
                (key, value) -> System.out.println(key + " -> " + value)
        );
    }
}
