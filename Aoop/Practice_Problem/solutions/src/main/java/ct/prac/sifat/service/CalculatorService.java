package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public boolean isDivisionByZero(String op, double second) {
        return (op.equals("div") || op.equals("mod")) && second == 0;
    }

    public double calculate(double a, String op, double b) {
        switch (op) {
            case "add": return a + b;
            case "sub": return a - b;
            case "mul": return a * b;
            case "div": return a / b;
            case "mod": return a % b;
            case "pow": return Math.pow(a, b);
            default:    return 0;
        }
    }

    public String symbol(String op) {
        switch (op) {
            case "add": return "+";
            case "sub": return "-";
            case "mul": return "*";
            case "div": return "/";
            case "mod": return "%";
            case "pow": return "^";
            default:    return "?";
        }
    }
}
