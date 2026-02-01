package model;

import model.Validatable;

public class Mission extends Entity implements Validatable {

    private Planet planet;

    public Mission(int id, String name, Planet planet) {
        super(id, name);
        this.planet = planet;
    }

    public Planet getPlanet() { return planet; }

    @Override
    public String getType() {
        return "Mission";
    }
    @Override
    public boolean isValid() {
        return planet != null;
    }
}
