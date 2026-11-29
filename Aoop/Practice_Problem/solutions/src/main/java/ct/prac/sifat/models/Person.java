package ct.prac.sifat.models;

import java.time.LocalDate;

public class Person {
    private String name;
    private LocalDate dob;

    public Person(String name, LocalDate dob) {
        this.name = name;
        this.dob = dob;
    }

    public String getName() { return name; }
    public LocalDate getDob() { return dob; }
}
