package service;

import repository.SalvageItemRepository;
import exceptions.InvalidInputException;

public class SalvageItemService {

    private SalvageItemRepository repo = new SalvageItemRepository();

    public void createItem(String name, double value, int danger, int missionId) {

        if (name == null || name.isBlank())
            throw new InvalidInputException("Item name is empty");

        if (value <= 0)
            throw new InvalidInputException("Value must be > 0");

        if (danger < 0 || danger > 10)
            throw new InvalidInputException("Danger must be 0-10");

        repo.create(name, value, danger, missionId);
    }

    public void deleteItem(int id) {

        if (id <= 0)
            throw new InvalidInputException("Invalid item id");

        repo.delete(id);
    }


}
