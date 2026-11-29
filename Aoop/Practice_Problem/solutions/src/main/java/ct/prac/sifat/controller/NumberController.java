package ct.prac.sifat.controller;

import ct.prac.sifat.models.NumberRequest;
import ct.prac.sifat.service.NumberService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NumberController {

    private final NumberService numberService;

    public NumberController(NumberService numberService) {
        this.numberService = numberService;
    }

    @GetMapping("/number")
    public String form() {
        return "number";
    }

    @PostMapping("/number")
    public String check(@RequestParam int number,
                        @RequestParam String type,
                        Model model) {

        NumberRequest request = new NumberRequest(number, type);

        model.addAttribute("numberCheck", request);
        model.addAttribute("answer", numberService.check(request.getNumber(), request.getType()));
        return "number";
    }
}
