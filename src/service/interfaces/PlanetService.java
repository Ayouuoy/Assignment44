package service.interfaces;

import model.Planet;
import java.util.List;

public interface PlanetService {
    void create(Planet p);
    Planet getById(int id);
    List<Planet> getAll();
}
