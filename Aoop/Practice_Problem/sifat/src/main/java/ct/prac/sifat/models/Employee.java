package ct.prac.sifat.models;

public class Employee {

    private String name;
    private double basic;

    public Employee(String name ,double basic) {
        this.basic = basic;
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getBasic() {
        return basic;
    }

    public void setBasic(double basic) {
        this.basic = basic;
    }
}
