package model;

import model.Validatable;

public class Planet extends Entity implements Validatable {

    private int hazardLevel;

    public Planet(int id, String name, int hazard) {
        super(id, name);
        this.hazardLevel = hazard;
    }

    public int getHazardLevel() { return hazardLevel; }

    @Override
    public String getType() {
        return "Planet";
    }
    @Override
    public boolean isValid() {
        return hazardLevel >= 0 && hazardLevel <= 10;
    }
}
