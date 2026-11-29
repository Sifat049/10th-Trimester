package ct.prac.sifat.controller;

import ct.prac.sifat.models.Person;
import ct.prac.sifat.service.AgeService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class AgeController {

    private final AgeService ageService;

    public AgeController(AgeService ageService) {
        this.ageService = ageService;
    }

    @GetMapping("/age")
    public String form() {
        return "age";
    }

    @PostMapping("/age")
    public String findAge(@RequestParam String name,
                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dob,
                          Model model) {

        LocalDate today = LocalDate.now();

        if (dob.isAfter(today)) {
            model.addAttribute("error", "Date of birth cannot be in the future");
            return "age";
        }

        Person person = new Person(name, dob);

        model.addAttribute("person", person);
        model.addAttribute("age", ageService.calculateAge(dob, today));
        model.addAttribute("dayOfWeek", ageService.dayOfWeek(dob));
        model.addAttribute("daysToBirthday", ageService.daysToNextBirthday(dob, today));
        model.addAttribute("leap", ageService.isLeapYearBirth(dob) ? "Yes" : "No");
        return "age";
    }
}
