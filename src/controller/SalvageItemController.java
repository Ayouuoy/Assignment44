package controller;

import service.SalvageItemService;

public class SalvageItemController {

    private SalvageItemService service = new SalvageItemService();

    public void create(String name, double value, int danger, int missionId) {
        service.createItem(name, value, danger, missionId);
        System.out.println("Item created");
    }

    public void delete(int id) {
        service.deleteItem(id);
        System.out.println("Item deleted");
    }

}
