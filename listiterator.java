import java.util.*;

public class listiterator {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("aishu");
        students.add("nivetha");
        students.add("dharshu");
        students.add("rathi");
        students.add("rakshaga");
        ListIterator<String> itr = students.listIterator();
        while (itr.hasPrevious()) {
            String name = itr.previous();
            if (name.equals("aishu")) {
                itr.remove();// romove the element which the give input is equal to the name.
            }
        }
        System.out.println("updated students list:");
        System.out.println(students);
    }

}
