package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

@Service
public class PasswordService {

    public boolean hasUppercase(String p) {
        for (char c : p.toCharArray()) {
            if (Character.isUpperCase(c)) return true;
        }
        return false;
    }

    public boolean hasDigit(String p) {
        for (char c : p.toCharArray()) {
            if (Character.isDigit(c)) return true;
        }
        return false;
    }

    public boolean hasSpecial(String p) {
        for (char c : p.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) return true;
        }
        return false;
    }

    // 4 ta condition: length >= 8, uppercase, digit, special
    public String strength(String p) {
        int score = 0;
        if (p.length() >= 8) score++;
        if (hasUppercase(p)) score++;
        if (hasDigit(p)) score++;
        if (hasSpecial(p)) score++;

        if (score == 4) return "Strong";
        else if (score >= 2) return "Medium";
        else return "Weak";
    }
}
