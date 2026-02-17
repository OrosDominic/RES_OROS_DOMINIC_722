package org.example;
import controller.SpaceController;
import repo.SpaceRepo;
import service.SpaceService;
import ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        SpaceRepo repo = new SpaceRepo();
        SpaceService service = new SpaceService();
        SpaceController controller = new SpaceController(repo, service);

        new ConsoleUI(controller).run();
    }
}

