package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

import java.math.BigInteger;

@Service
public class NumberService {

    public String check(int n, String type) {
        switch (type) {
            case "even":       return n % 2 == 0 ? n + " is Even" : n + " is Odd";
            case "prime":      return isPrime(n) ? n + " is Prime" : n + " is NOT Prime";
            case "palindrome": return isPalindrome(n) ? n + " is a Palindrome" : n + " is NOT a Palindrome";
            case "factorial":  return n < 0 || n > 50 ? "Enter 0 to 50 for factorial"
                                                       : n + "! = " + factorial(n);
            case "fibonacci":  return n < 1 || n > 50 ? "Enter 1 to 50 for Fibonacci"
                                                       : fibonacci(n);
            default:           return "Unknown check";
        }
    }

    public boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public boolean isPalindrome(int n) {
        String s = String.valueOf(Math.abs(n));
        return new StringBuilder(s).reverse().toString().equals(s);
    }

    public BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public String fibonacci(int terms) {
        StringBuilder sb = new StringBuilder();
        long a = 0, b = 1;
        for (int i = 0; i < terms; i++) {
            sb.append(a);
            if (i < terms - 1) sb.append(", ");
            long next = a + b;
            a = b;
            b = next;
        }
        return sb.toString();
    }
}
