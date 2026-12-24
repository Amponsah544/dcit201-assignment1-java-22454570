// Name: Amponsah Dennis
// Student ID: 22454570
// Question: Q4 - Polymorphism

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}