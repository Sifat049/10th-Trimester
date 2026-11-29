package ct.prac.sifat.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PracticeHomeController {

    @GetMapping("/practice")
    public String home() {
        return "practice";
    }
}
