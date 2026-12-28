// Name: George Tawiah | Student ID: 22455745 | Question: Q3 (Polymorphism)
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
