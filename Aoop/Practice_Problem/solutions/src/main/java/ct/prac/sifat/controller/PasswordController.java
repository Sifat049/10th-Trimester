package ct.prac.sifat.controller;

import ct.prac.sifat.models.UserAccount;
import ct.prac.sifat.service.PasswordService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PasswordController {

    private final PasswordService passwordService;

    public PasswordController(PasswordService passwordService) {
        this.passwordService = passwordService;
    }

    @GetMapping("/password")
    public String form() {
        return "password";
    }

    @PostMapping("/password")
    public String check(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        UserAccount account = new UserAccount(username, password);
        String p = account.getPassword();

        model.addAttribute("account", account);
        model.addAttribute("length", p.length());
        model.addAttribute("upper", passwordService.hasUppercase(p) ? "Yes" : "No");
        model.addAttribute("digit", passwordService.hasDigit(p) ? "Yes" : "No");
        model.addAttribute("special", passwordService.hasSpecial(p) ? "Yes" : "No");
        model.addAttribute("strength", passwordService.strength(p));
        return "password";
    }
}
