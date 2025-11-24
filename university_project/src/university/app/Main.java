package university.app;

import university.university.*;

public class Main {
    public static void main(String[] args) {

        University uni = new University("KZI", "Odessa");

        Student s1 = new Student("Дмитро Жиляєв", 101, "ІТ", "КБ-31");
        Teacher t1 = new Teacher("Куляк Андрій Анатолійович", "Програмування", 12);
        Staff st1 = new Staff("Таня Владова)", "Президент світу", 301);
        Administration admin = new Administration("admin", "чувак", 1, "chuvak@uni.ua");

        Course course = new Course("JavaProgramming", 1001, 60, "Exam", t1);
        uni.addCourse(course);
        uni.addStudent(s1);
        uni.hireTeacher(t1);

        Dormitory dorm = new Dormitory(1, 50);
        uni.setDormitory(dorm);
        dorm.addStudent(s1);

        Library lib = new Library(2000);
        uni.setLibrary(lib);

        Menu menu = new Menu();
        menu.addDish("суп", 45.0);
        menu.addDish("котлет", 50.0);
        uni.setMenu(menu);

        Portal portal = new Portal("dimas", "wow", 1);
        portal.login();

        System.out.println(uni);
        System.out.println(s1);
        System.out.println(t1);
        System.out.println(lib);
        System.out.println(dorm);
        System.out.println(menu);
        System.out.println(portal);

        // poly

        System.out.println("\n=== поліморфізм: виклики через Person ===");

        Person[] people = { s1, t1, st1, admin };

        for (Person p : people) {
            p.showInfo();
            p.work();
            p.report();
            System.out.println("Роль: " + p.getRole());
            System.out.println();
        }

        uni.internalReport();
    }
}
