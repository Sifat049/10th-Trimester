package ct.prac.sifat.controller;

import ct.prac.sifat.models.BookIssue;
import ct.prac.sifat.service.FineService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @GetMapping("/fine")
    public String form() {
        return "fine";
    }

    @PostMapping("/fine")
    public String calculate(@RequestParam String student,
                            @RequestParam String book,
                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate issueDate,
                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate,
                            Model model) {

        if (returnDate.isBefore(issueDate)) {
            model.addAttribute("error", "Return date cannot be before issue date");
            return "fine";
        }

        BookIssue issue = new BookIssue(student, book, issueDate, returnDate);

        long kept = fineService.daysKept(issue.getIssueDate(), issue.getReturnDate());
        long late = fineService.daysLate(kept);
        long fine = fineService.fine(late);

        model.addAttribute("issue", issue);
        model.addAttribute("kept", kept);
        model.addAttribute("late", late);
        model.addAttribute("fine", fine);
        model.addAttribute("status", fine > 0 ? "Fine Due" : "No Fine");
        return "fine";
    }
}
