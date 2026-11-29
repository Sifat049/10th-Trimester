package ct.prac.sifat.controller;

import ct.prac.sifat.models.CalcRequest;
import ct.prac.sifat.service.CalculatorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/calculator")
    public String form() {
        return "calculator";
    }

    @PostMapping("/calculator")
    public String calculate(@RequestParam double first,
                            @RequestParam String operation,
                            @RequestParam double second,
                            Model model) {

        CalcRequest request = new CalcRequest(first, operation, second);
        String symbol = calculatorService.symbol(operation);

        model.addAttribute("expression", first + " " + symbol + " " + second);

        if (calculatorService.isDivisionByZero(operation, second)) {
            model.addAttribute("message", "Error: cannot divide by zero");
            return "calculator";
        }

        double answer = calculatorService.calculate(request.getFirst(),
                                                    request.getOperation(),
                                                    request.getSecond());
        model.addAttribute("answer", answer);
        model.addAttribute("message", "Calculation successful");
        return "calculator";
    }
}
