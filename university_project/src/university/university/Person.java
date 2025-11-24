package university.university;

public abstract class Person {
    protected String fullName;

    public Person(String fullName) {
        this.fullName = fullName;
    }

    public void showInfo() {
        System.out.println("Інформація про особу: " + fullName);
    }

    public String getFullName() {
        return fullName;
    }

    public abstract void work();
    public abstract void report();
    public abstract String getRole();
}
