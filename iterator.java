import java.util.*;

public class iterator {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("aishu");
        students.add("nivetha");
        students.add("dharshu");
        students.add("rathi");
        students.add("rakshaga");
        Iterator<String> itr = students.iterator();
        while (itr.hasNext()) {
            String name = itr.next();
            if (name.equals("aishu")) {
                itr.hasNext();// access the element whether it is present or not.
                itr.next();// returns the elements in the list
                itr.remove();// romove the element which the give input is equal to the name.
            }
        }
        System.out.println("updated students list:");
        System.out.println(students);
    }

}
