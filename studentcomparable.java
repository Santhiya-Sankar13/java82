import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student s) {
        return this.marks - s.marks;

    }
}

public class studentcomparable {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "ABC", 85));
        students.add(new Student(102, "XYZ", 95));
        students.add(new Student(103, "LMN", 55));
        students.add(new Student(104, "SBS", 85));
        students.add(new Student(105, "WXY", 95));
        Collections.sort(students);
        System.out.println("Students sorted by marks");
        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}
