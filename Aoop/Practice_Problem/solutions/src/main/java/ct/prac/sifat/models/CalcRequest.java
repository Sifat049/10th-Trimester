package ct.prac.sifat.models;

public class CalcRequest {
    private double first;
    private String operation;
    private double second;

    public CalcRequest(double first, String operation, double second) {
        this.first = first;
        this.operation = operation;
        this.second = second;
    }

    public double getFirst() { return first; }
    public String getOperation() { return operation; }
    public double getSecond() { return second; }
}
