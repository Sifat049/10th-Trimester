package ct.prac.sifat.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.Year;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

@Service
public class AgeService {

    public Period calculateAge(LocalDate dob, LocalDate today) {
        return Period.between(dob, today);
    }

    public String dayOfWeek(LocalDate dob) {
        return dob.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }

    public long daysToNextBirthday(LocalDate dob, LocalDate today) {
        LocalDate next = dob.withYear(today.getYear());
        if (next.isBefore(today)) {
            next = next.plusYears(1);
        }
        return ChronoUnit.DAYS.between(today, next);
    }

    public boolean isLeapYearBirth(LocalDate dob) {
        return Year.isLeap(dob.getYear());
    }
}
