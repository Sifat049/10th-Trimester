package ct.prac.sifat.models;

public class BankAccount {
    private String holder;
    private double principal;
    private double rate;
    private double years;

    public BankAccount(String holder, double principal, double rate, double years) {
        this.holder = holder;
        this.principal = principal;
        this.rate = rate;
        this.years = years;
    }

    public String getHolder() { return holder; }
    public double getPrincipal() { return principal; }
    public double getRate() { return rate; }
    public double getYears() { return years; }
}
