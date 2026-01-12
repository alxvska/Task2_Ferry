package ferry.model;

public class Car {
    private final int id;
    private final CarType type;
    private final int area;
    private final int weight;

    public Car(int id, CarType type, int area, int weight) {
        this.id = id;
        this.type = type;
        this.area = area;
        this.weight = weight;
    }

    public int getId() { return id; }
    public int getArea() { return area; }
    public int getWeight() { return weight; }

    @Override
    public String toString() {
        return "Car#" + id + " (" + type + ")";
    }
}

