public class studentconstructor {

    String name;
    int age;

    void display() {
        System.out.println("Student name:" + name);
        System.out.println("Student age:" + age);
    }

    public static void main(String[] args) {
        studentconstructor s1 = new studentconstructor();
        s1.display();
    }
}
