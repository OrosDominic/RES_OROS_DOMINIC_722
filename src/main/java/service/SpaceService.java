package service;

import model.Astronaut;
import model.AstronautStatus;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

//ex2
public class SpaceService {

    public List<Astronaut> filterActiveBySpacecraft(List<Astronaut> astronauts, String spacecraft) {
        List<Astronaut> result = new ArrayList<>();

        for (Astronaut a : astronauts) {
            if (a.getSpacecraft() != null && a.getSpacecraft().equals(spacecraft) && a.getStatus() == AstronautStatus.ACTIVE) {
                result.add(a);
            }
        }
        return result;
    }
}