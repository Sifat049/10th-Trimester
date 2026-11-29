package ct.prac.sifat.controller;

import ct.prac.sifat.models.StudentMarks;
import ct.prac.sifat.service.MarksService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MarksController {

    private final MarksService marksService;

    public MarksController(MarksService marksService) {
        this.marksService = marksService;
    }

    @GetMapping("/marks")
    public String form() {
        return "marks";
    }

    @PostMapping("/marks")
    public String submit(@RequestParam String name,
                         @RequestParam int id,
                         @RequestParam double math,
                         @RequestParam double english,
                         @RequestParam double science,
                         Model model) {

        if (outOfRange(math) || outOfRange(english) || outOfRange(science)) {
            model.addAttribute("error", "Each mark must be between 0 and 100");
            return "marks";
        }

        StudentMarks student = new StudentMarks(name, id, math, english, science);

        double total = marksService.total(math, english, science);
        double average = marksService.average(total);

        model.addAttribute("student", student);
        model.addAttribute("total", total);
        model.addAttribute("average", average);
        model.addAttribute("grade", marksService.grade(average));
        model.addAttribute("status", marksService.passOrFail(average));
        return "marks";
    }

    private boolean outOfRange(double mark) {
        return mark < 0 || mark > 100;
    }
}
