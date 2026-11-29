package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

@Service
public class TemperatureService {

    public double toCelsius(double value, String unit) {
        if (unit.equals("F")) {
            return (value - 32) * 5 / 9;
        }
        return value;
    }

    public double toFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public double toKelvin(double celsius) {
        return celsius + 273.15;
    }

    public String weather(double celsius) {
        if (celsius >= 30) return "Hot";
        else if (celsius >= 15) return "Pleasant";
        else return "Cold";
    }

    public double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
