package ct.prac.sifat.controller;

import ct.prac.sifat.models.BillItem;
import ct.prac.sifat.service.BillService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping("/bill")
    public String form() {
        return "bill";
    }

    @PostMapping("/bill")
    public String generate(@RequestParam String itemName,
                           @RequestParam double unitPrice,
                           @RequestParam int quantity,
                           @RequestParam String category,
                           Model model) {

        BillItem item = new BillItem(itemName, unitPrice, quantity, category);

        double subtotal = billService.subtotal(unitPrice, quantity);
        double discount = billService.discount(subtotal, category);
        double vat = billService.vat(subtotal - discount);
        double total = billService.total(subtotal, discount, vat);

        model.addAttribute("item", item);
        model.addAttribute("discountPercent", billService.discountPercent(category));
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("discount", discount);
        model.addAttribute("vat", vat);
        model.addAttribute("total", total);
        return "bill";
    }
}
