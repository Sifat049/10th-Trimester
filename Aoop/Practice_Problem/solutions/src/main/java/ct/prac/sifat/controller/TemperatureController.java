package ct.prac.sifat.controller;

import ct.prac.sifat.models.TemperatureReading;
import ct.prac.sifat.service.TemperatureService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TemperatureController {

    private final TemperatureService temperatureService;

    public TemperatureController(TemperatureService temperatureService) {
        this.temperatureService = temperatureService;
    }

    @GetMapping("/temperature")
    public String form() {
        return "temperature";
    }

    @PostMapping("/temperature")
    public String convert(@RequestParam String city,
                          @RequestParam double value,
                          @RequestParam String unit,
                          Model model) {

        TemperatureReading reading = new TemperatureReading(city, value, unit);

        double celsius = temperatureService.toCelsius(reading.getValue(), reading.getUnit());

        model.addAttribute("reading", reading);
        model.addAttribute("celsius", temperatureService.round2(celsius));
        model.addAttribute("fahrenheit", temperatureService.round2(temperatureService.toFahrenheit(celsius)));
        model.addAttribute("kelvin", temperatureService.round2(temperatureService.toKelvin(celsius)));
        model.addAttribute("weather", temperatureService.weather(celsius));
        return "temperature";
    }
}
