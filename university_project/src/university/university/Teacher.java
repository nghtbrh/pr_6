package university.university;

public class Teacher extends Person {
    protected String department;
    protected int experience;

    public Teacher(String fullName, String department, int experience) {
        super(fullName);
        this.department = department;
        this.experience = experience;
    }

    public void gradeStudent(Student s, int grade) {
        System.out.println(fullName + " поставив оцінку " + grade + " студенту " + s.getFullName());
    }

    @Override
    public void showInfo() {
        System.out.println("Викладач: " + fullName + " (" + department + ")");
    }

    @Override
    public void work() {
        System.out.println("Teacher.work(): викладач " + fullName + " проводить заняття");
    }

    @Override
    public void report() {
        System.out.println("Teacher.report(): викладач " + fullName + " подає звіт по кафедрі");
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    @Override
    public String toString() {
        return "Teacher{" + fullName + ", кафедра: " + department + "}";
    }
}
