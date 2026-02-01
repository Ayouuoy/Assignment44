package model;

public class Artifact extends SalvageItem {

    public Artifact(int id, String name, double value, int dangerLevel) {
        super(id, name, value, dangerLevel);
    }

    @Override
    public int calculateRisk() {
        return dangerLevel * 2;
    }

    @Override
    public String getItemType() {
        return "Organic Artifact";
    }

    @Override
    public String getType() {
        return "SalvageItem";
    }

}
