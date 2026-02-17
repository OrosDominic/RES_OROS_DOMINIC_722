package controller;

import model.*;
import repo.SpaceRepo;
import service.SpaceService;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.attribute.UserDefinedFileAttributeView;
import java.util.List;

public class SpaceController {
    private final SpaceRepo repo;
    private final SpaceService service;

    private List<Astronaut> astronauts;
    private List<MissionEvent> events;
    private List<Supply> supplies;

    public SpaceController(SpaceRepo repo, SpaceService service) {
        this.repo = repo;
        this.service = service;
    }

    //ex1
    public void loadData(String astronautsPath, String eventsPath, String suppliesPath) throws IOException {
        astronauts = repo.loadAstronauts(astronautsPath);
        events = repo.loadEvents(eventsPath);
        supplies = repo.loadFines(suppliesPath);
    }

    //ex1
    public int getAstronautsCount() {return astronauts.size();}
    public int getEventsCount() {
        return events.size();
    }
    public int getSuppliesCount() {return supplies.size();}

    public List<Astronaut> getAstronauts() {return astronauts;}

    //ex2
    public List<Astronaut> getActiveAstronautsFromSpacecraft(String spacecraft) {
        return service.filterActiveBySpacecraft(astronauts, spacecraft);
    }

    //ex3
    public void sortAstronauts() {
        service.sortAstronautsByExperienceLevelNameAsc(astronauts);
    }

    //ex4
    public void writeSortedAstronautsToFile(String fileName) throws FileNotFoundException {
        service.writeAstronautsToFile(astronauts, fileName);
    }
}