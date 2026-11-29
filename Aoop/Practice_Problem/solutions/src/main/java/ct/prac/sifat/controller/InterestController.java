package ct.prac.sifat.controller;

import ct.prac.sifat.models.BankAccount;
import ct.prac.sifat.service.InterestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InterestController {

    private final InterestService interestService;

    public InterestController(InterestService interestService) {
        this.interestService = interestService;
    }

    @GetMapping("/interest")
    public String form() {
        return "interest";
    }

    @PostMapping("/interest")
    public String calculate(@RequestParam String holder,
                            @RequestParam double principal,
                            @RequestParam double rate,
                            @RequestParam double years,
                            Model model) {

        BankAccount account = new BankAccount(holder, principal, rate, years);
        double interest = interestService.calculateInterest(principal, rate, years);

        model.addAttribute("account", account);
        model.addAttribute("interest", interest);
        model.addAttribute("total", interestService.calculateTotal(principal, interest));
        return "interest";
    }
}
