import java.util.*;

public class listiteratorpractice {
    public static void main(String[] args) {
        ArrayList<String> subject = new ArrayList<>();
        subject.add("python");
        subject.add("java");
        subject.add("data structure");
        subject.add("html");
        subject.add("tamil");
        ListIterator<String> itr = subject.listIterator();
        System.out.println(("forward direction:"));
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        System.out.println();
        System.out.println("backward direction:");
        while (itr.hasPrevious()) {
            System.out.println(itr.previous());
        }
        System.out.println();
    }
}
