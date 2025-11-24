package university.university;

public class Student extends Person {
    protected int studentID;
    protected String faculty;
    protected String group;

    public Student(String fullName, int studentID, String faculty, String group) {
        super(fullName);
        this.studentID = studentID;
        this.faculty = faculty;
        this.group = group;
    }

    @Override
    public void showInfo() {
        System.out.println("Студент: " + fullName + " (" + faculty + ", група " + group + ")");
    }

    void updateGroup(String newGroup) { // package-private
        this.group = newGroup;
    }

    @Override
    public void work() {
        System.out.println("Student.work(): студент " + fullName + " навчається");
    }

    @Override
    public void report() {
        System.out.println("Student.report(): студент " + fullName + " звітує про виконані завдання");
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String toString() {
        return "Student{" + fullName + ", " + faculty + ", " + group + "}";
    }
}
