package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

@Service
public class InterestService {

    public double calculateInterest(double principal, double rate, double years) {
        return principal * rate * years / 100;
    }

    public double calculateTotal(double principal, double interest) {
        return principal + interest;
    }
}
