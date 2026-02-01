package service;

import model.Planet;
import repository.interfaces.CrudRepository;
import service.interfaces.PlanetService;
import java.util.List;

public class PlanetServiceI implements PlanetService {

    private CrudRepository<Planet> repo;

    public PlanetServiceI(CrudRepository<Planet> repo) {
        this.repo = repo;
    }

    @Override
    public void create(Planet p) {
        p.validate();
        repo.create(p);
    }
    @Override
    public Planet getById(int id) {
        return repo.getById(id);
    }
    @Override
    public List<Planet> getAll() {
        return repo.getAll();
    }
}
