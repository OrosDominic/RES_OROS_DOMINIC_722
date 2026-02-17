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
    //ex3
    public void sortAstronautsByExperienceLevelNameAsc(List<Astronaut> astronauts) {
        astronauts.sort((a, b) -> {
            int cmpSkill = Integer.compare(b.getExperienceLevel(), a.getExperienceLevel()); // desc
            if (cmpSkill != 0) return cmpSkill;
            return a.getName().compareToIgnoreCase(b.getName()); // asc
        });
    }

    //ex4
    public void writeAstronautsToFile(List<Astronaut> astronauts, String fileName) throws FileNotFoundException {
        PrintWriter w = new PrintWriter(fileName);
        for (Astronaut a : astronauts) {
            w.println(a);
        }
        w.close();
    }
}