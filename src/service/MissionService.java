package service;

import repository.MissionRepository;
import exceptions.InvalidInputException;

public class MissionService {

    private MissionRepository repository = new MissionRepository();

    public void createMission(String name, int planetId) {
        if (name == null) {
            throw new InvalidInputException("Mission name cannot be empty");
        }
        repository.create(name, planetId);
    }

    public void deleteMission(int id) {
        if (id <= 0) {
            throw new InvalidInputException("Invalid mission id");
        }
        repository.delete(id);
    }
}
