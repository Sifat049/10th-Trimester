package ct.prac.sifat.models;

public class TemperatureReading {
    private String city;
    private double value;
    private String unit;   // "C" or "F"

    public TemperatureReading(String city, double value, String unit) {
        this.city = city;
        this.value = value;
        this.unit = unit;
    }

    public String getCity() { return city; }
    public double getValue() { return value; }
    public String getUnit() { return unit; }
}
