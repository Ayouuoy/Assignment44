package model;

public abstract class SalvageItem extends Entity
        implements Valuable, Risky {

    protected double value;
    protected int dangerLevel;

    public SalvageItem(int id, String name, double value, int dangerLevel) {
        super(id, name);
        setValue(value);
        setDangerLevel(dangerLevel);
    }

    public abstract String getItemType();

    public boolean isHighValue() {
        return value > 1000;
    }

    @Override
    public boolean isValid() {
        return value > 0 && dangerLevel >= 0;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Value isnt positive");
        }
        this.value = value;
    }

    public int getDangerLevel() {
        return dangerLevel;
    }

    public void setDangerLevel(int dangerLevel) {
        if (dangerLevel < 0 || dangerLevel > 10) {
            throw new IllegalArgumentException("Danger level must be 0–10");
        }
        this.dangerLevel = dangerLevel;
    }
}