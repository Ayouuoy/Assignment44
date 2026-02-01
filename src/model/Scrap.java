package model;

public class Scrap extends SalvageItem {

    public Scrap(int id, String name, double value, int dangerLevel) {
        super(id, name, value, dangerLevel);
    }

    @Override
    public int calculateRisk() {
        return dangerLevel;
    }

    @Override
    public String getItemType() {
        return "Scrap";
    }

    @Override
    public String getType() {
        return "SalvageItem";
    }

}
