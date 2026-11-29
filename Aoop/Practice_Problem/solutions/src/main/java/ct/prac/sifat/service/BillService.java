package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

@Service
public class BillService {

    public double subtotal(double unitPrice, int quantity) {
        return unitPrice * quantity;
    }

    // Electronics 10%, Grocery 5%, Clothing 15%
    public double discountPercent(String category) {
        switch (category) {
            case "Electronics": return 10;
            case "Grocery":     return 5;
            case "Clothing":    return 15;
            default:            return 0;
        }
    }

    public double discount(double subtotal, String category) {
        return subtotal * discountPercent(category) / 100;
    }

    // VAT 5% discount-er por
    public double vat(double afterDiscount) {
        return afterDiscount * 0.05;
    }

    public double total(double subtotal, double discount, double vat) {
        return subtotal - discount + vat;
    }
}
