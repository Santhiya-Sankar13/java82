import java.util.Scanner;

public class studenttopper {
    private String name;
    private int mark;

    studenttopper(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public String getName() {
        return name;

    }

    public int getMark() {
        return mark;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studenttopper s1 = new studenttopper("arun", 90);
        studenttopper s2 = new studenttopper("bala", 80);
        studenttopper s3 = new studenttopper("catherine", 95);
        studenttopper Topper = s3;
        if (s1.getMark() > Topper.getMark()) {
            Topper = s1;
        }
        if (s2.getMark() > Topper.getMark()) {
            Topper = s2;
        }
        System.out.println("name:" + Topper.getName());
        System.out.println("mark:" + Topper.getMark());
    }

}
