import java.util.*;

public class map {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();
        students.put(101, "abc");
        students.put(102, "xyz");
        students.put(103, "lmn");
        students.put(104, "spq");
        System.out.println("Displkay all students records");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        System.out.println(students.get(102));
        System.out.println(students.containsKey(103));
        students.put(103, "EEE");
        System.out.println(students.get(103));

    }

}
