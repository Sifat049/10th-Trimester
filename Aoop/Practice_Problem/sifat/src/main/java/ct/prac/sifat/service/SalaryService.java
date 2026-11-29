package ct.prac.sifat.service;

import org.springframework.stereotype.Service;
@Service
public class SalaryService {
    public double calculateBonus(double basic){
        return basic * 0.20;
    }
    public double calculateTax(double basic){
        if(basic > 50000){
            return basic * 0.10;
        }
        return 0;
    }
    public double calculateNetSalary(double basic){
        return basic + calculateBonus(basic) - calculateTax(basic);
    }
}
