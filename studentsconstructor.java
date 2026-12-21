public class studentsconstructor {
    String name;
    int age;
    String department;

    public studentsconstructor() {
        name = "Unknown";
        age = 0;
        department = "Not assign";
    }

    public studentsconstructor(String n) {
        name = n;
        age = 20;
        department = "CS";
    }

    public studentsconstructor(String n, int a) {
        name = n;
        age = a;
        department = "EEE";
    }

    public studentsconstructor(String n, int a, String department) {
        name = n;
        age = a;
        this.department = department;
    }

    void displaystudent() {
        System.out.println("Student name:" + name);
        System.out.println("Student age:" + age);
        System.out.println("Student department:" + department);
    }

    public static void main(String[] args) {
        studentsconstructor s1 = new studentsconstructor();
        studentsconstructor s2 = new studentsconstructor("ABC");
        studentsconstructor s3 = new studentsconstructor("XYZ", 20);
        studentsconstructor s4 = new studentsconstructor("DFG", 26, "AIDS");

        s1.displaystudent();
        s2.displaystudent();
        s3.displaystudent();
        s4.displaystudent();
    }
}
