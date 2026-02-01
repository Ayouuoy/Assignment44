package controller;

import model.Planet;
import service.interfaces.PlanetService;

public class PlanetController {

    private PlanetService service;

    public PlanetController(PlanetService service) {
        this.service = service;
    }

    public void createPlanet(String name, int hazard) {
        service.create(new Planet(0, name, hazard));
        System.out.println("Planet created");
    }
}
