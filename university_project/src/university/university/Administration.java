package university.university;

public class Administration extends Person {
    protected String role;
    protected int id;
    protected String email;

    public Administration(String role, String fullName, int id, String email) {
        super(fullName);
        this.role = role;
        this.id = id;
        this.email = email;
    }

    public void approveDocument(Document doc) {
        System.out.println(fullName + " затвердив документ: " + doc.getTitle());
    }

    @Override
    public void work() {
        System.out.println("Administration.work(): адміністратор " + fullName + " керує процесами");
    }

    @Override
    public void report() {
        System.out.println("Administration.report(): адміністратор " + fullName + " подає адміністративний звіт");
    }

    @Override
    public String getRole() {
        return "Administration";
    }

    @Override
    public String toString() {
        return "Administration{" + role + ", " + fullName + "}";
    }
}
