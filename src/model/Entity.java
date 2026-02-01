package model;

public abstract class Entity {

    private int id;
    private String name;

    public Entity(int id, String name) {
        this.id = id;
        setName(name);
    }

    public abstract String getType();
    public abstract boolean isValid();

    public void printInfo() {
        System.out.println(getType() + ":" + name);
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null)
            throw new IllegalArgumentException("empty");
        this.name = name;
    }
}
