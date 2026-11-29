package ct.prac.sifat.controller;


import ct.prac.sifat.models.Employee;
import ct.prac.sifat.service.SalaryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeeControllers {
    private final SalaryService salaryService;

    public EmployeeControllers(SalaryService salaryService){
        this.salaryService = salaryService;
    }

    @GetMapping ("/")
    public String home(){
        return "index";
    }
    @PostMapping("/calculate")
    public  String calculate(@RequestParam String name,
                             @RequestParam double basic,
                             Model model){
        Employee employee = new Employee(name, basic);
        model.addAttribute("employee", employee);
        model.addAttribute("bonus", salaryService.calculateBonus(basic));
        model.addAttribute("tax", salaryService.calculateTax(basic));
        model.addAttribute("net", salaryService.calculateNetSalary(basic));

        return "index";
    }
}

