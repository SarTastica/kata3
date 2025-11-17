package software.ulpgc.kata3.io;

import software.ulpgc.kata3.model.Title;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class FileTitleLoader implements TitleLoader{
    private final String filePath;
    private final TitleDeserializer deserializer;

    public FileTitleLoader(String filePath, TitleDeserializer deserializer) {
        this.filePath = filePath;
        this.deserializer = deserializer;
    }

    @Override
    public List<Title> loadTitles() {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            reader.readLine(); // skip header

            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo el archivo: " + filePath, e);
        }

        return deserializer.deserialize(lines);
    }
}
