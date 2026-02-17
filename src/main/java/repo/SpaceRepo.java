package repo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Astronaut;
import model.MissionEvent;
import model.Supply;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class SpaceRepo {
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Astronaut> loadAstronauts(String path) throws IOException {
        return mapper.readValue(new File(path), new TypeReference<List<Astronaut>>() {});
    }

    public List<MissionEvent> loadEvents(String path) throws IOException {
        return mapper.readValue(new File(path), new TypeReference<List<MissionEvent>>() {});
    }

    public List<Supply> loadFines(String path) throws IOException {
        return mapper.readValue(new File(path), new TypeReference<List<Supply>>() {});
    }

}
