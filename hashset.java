import java.util.HashSet;

public class hashset {
    public static void main(String[] args) {
        HashSet<String> courses = new HashSet<>();
        courses.add("Java");
        courses.add("Python");
        courses.add("C++");
        courses.add("Java");
        System.out.println("Is Java available? " + courses.contains("Java"));
        courses.remove("C++");
        System.out.println("Courses: " + courses);
        System.out.println("Total courses: " + courses.size());
    }
}
