package software.ulpgc.kata3.io;

import software.ulpgc.kata3.model.Title;

import java.util.ArrayList;
import java.util.List;

public class TsvTitleDeserializer implements TitleDeserializer{
    @Override
    public List<Title> deserialize(List<String> lines) {
        List<Title> titles = new ArrayList<>();

        for(String line : lines){
            String[] fields = line.split("\t");

            if(fields.length > 2){
                String id = fields[0];
                String name = fields[2];
                titles.add(new Title(id, name));
            }
        }
        return titles;
    }
}
