package ct.prac.sifat.models;

public class StudentMarks {
    private String name;
    private int id;
    private double math;
    private double english;
    private double science;

    public StudentMarks(String name, int id, double math, double english, double science) {
        this.name = name;
        this.id = id;
        this.math = math;
        this.english = english;
        this.science = science;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public double getMath() { return math; }
    public double getEnglish() { return english; }
    public double getScience() { return science; }
}
