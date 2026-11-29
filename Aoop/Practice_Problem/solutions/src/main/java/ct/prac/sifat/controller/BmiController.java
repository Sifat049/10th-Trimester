package ct.prac.sifat.controller;

import ct.prac.sifat.models.BmiPerson;
import ct.prac.sifat.service.BmiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BmiController {

    private final BmiService bmiService;

    public BmiController(BmiService bmiService) {
        this.bmiService = bmiService;
    }

    @GetMapping("/bmi")
    public String form() {
        return "bmi";
    }

    @PostMapping("/bmi")
    public String calculate(@RequestParam String name,
                            @RequestParam double weight,
                            @RequestParam double height,
                            Model model) {

        if (weight <= 0 || height <= 0) {
            model.addAttribute("error", "Weight and height must be greater than 0");
            return "bmi";
        }

        BmiPerson person = new BmiPerson(name, weight, height);
        double bmi = bmiService.calculateBmi(person.getWeight(), person.getHeight());

        model.addAttribute("person", person);
        model.addAttribute("bmi", bmi);
        model.addAttribute("category", bmiService.category(bmi));
        return "bmi";
    }
}
