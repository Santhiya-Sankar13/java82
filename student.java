public class student {
    String name;
    int roll;
    int mark;

    void studentdetials() {
        System.out.println("student name: " + name);
        System.out.println("student rollnumber: " + roll);
        System.out.println("student marks " + mark);

    }

    public static void main(String args[]) {
        student s1 = new student();
        s1.name = "sowmi";
        s1.roll = 345;
        s1.mark = 96;
        s1.studentdetials();
    }

    public void display() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'display'");
    }
}
