package ct.prac.sifat.models;

public class BmiPerson {
    private String name;
    private double weight;
    private double height;

    public BmiPerson(String name, double weight, double height) {
        this.name = name;
        this.weight = weight;
        this.height = height;
    }

    public String getName() { return name; }
    public double getWeight() { return weight; }
    public double getHeight() { return height; }
}
