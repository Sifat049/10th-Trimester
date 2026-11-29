package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class FineService {

    private static final int FREE_DAYS = 14;
    private static final int FINE_PER_DAY = 5;

    public long daysKept(LocalDate issue, LocalDate returned) {
        return ChronoUnit.DAYS.between(issue, returned);
    }

    public long daysLate(long daysKept) {
        return Math.max(0, daysKept - FREE_DAYS);
    }

    public long fine(long daysLate) {
        return daysLate * FINE_PER_DAY;
    }
}
