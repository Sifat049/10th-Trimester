package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

@Service
public class MarksService {

    public double total(double math, double english, double science) {
        return math + english + science;
    }

    public double average(double total) {
        return Math.round(total / 3 * 100.0) / 100.0;
    }

    public String grade(double average) {
        if (average >= 80) return "A";
        else if (average >= 70) return "B";
        else if (average >= 60) return "C";
        else if (average >= 50) return "D";
        else return "F";
    }

    public String passOrFail(double average) {
        return average >= 40 ? "Pass" : "Fail";
    }
}
