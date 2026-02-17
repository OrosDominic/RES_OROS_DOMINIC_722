package ui;
import controller.SpaceController;
import model.Astronaut;
import model.AstronautStatus;
import model.MissionEventType;
import model.SupplyType;

import java.util.List;
import java.util.Scanner;


public class ConsoleUI {
    private final SpaceController controller;

    public ConsoleUI(SpaceController spaceController) {
        this.controller = spaceController;
    }

    public void run() {
        try {
            controller.loadData("astronauts.json", "events.json", "supplies.json");

            System.out.println("Astronauts loaded: " + controller.getAstronautsCount());
            System.out.println("Events loaded: " + controller.getEventsCount());
            System.out.println("Supplies loaded: " + controller.getSuppliesCount());

            for (Astronaut a : controller.getAstronauts()) {
                System.out.println(a);
            }

            //ex2
            Scanner sc = new Scanner(System.in);
            System.out.print("Input spacecraft: ");
            String spacecraft = sc.nextLine();

            List<Astronaut> filtered = controller.getActiveAstronautsFromSpacecraft(spacecraft);
            for (Astronaut a : filtered) {
                System.out.println(a);
            }
            //ex3
            System.out.println("----- Sorted astronauts -----");

            controller.sortAstronauts();
            for (Astronaut a : controller.getAstronauts()) {
                System.out.println(a);
            }

            //ex4
            controller.writeSortedAstronautsToFile("astronauts_sorted.txt");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
