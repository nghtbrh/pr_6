package university.university;

public class Staff extends Person {
    protected String position;
    protected int id;

    public Staff(String fullName, String position, int id) {
        super(fullName);
        this.position = position;
        this.id = id;
    }

    @Override
    public void work() {
        System.out.println("Staff.work(): працівник " + fullName + " виконує службові обов'язки");
    }

    @Override
    public void report() {
        System.out.println("Staff.report(): працівник " + fullName + " подає робочий звіт");
    }

    @Override
    public String getRole() {
        return "Staff";
    }

    @Override
    public String toString() {
        return "Staff{" + fullName + ", посада: " + position + "}";
    }
}
