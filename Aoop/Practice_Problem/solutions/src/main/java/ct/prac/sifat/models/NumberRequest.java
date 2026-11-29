package ct.prac.sifat.models;

public class NumberRequest {
    private int number;
    private String type;

    public NumberRequest(int number, String type) {
        this.number = number;
        this.type = type;
    }

    public int getNumber() { return number; }
    public String getType() { return type; }
}
