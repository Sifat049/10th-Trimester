package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

@Service
public class BmiService {

    public double calculateBmi(double weight, double height) {
        double bmi = weight / (height * height);
        return Math.round(bmi * 100.0) / 100.0;   // 2 decimal
    }

    public String category(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 25) return "Normal";
        else if (bmi < 30) return "Overweight";
        else return "Obese";
    }
}
