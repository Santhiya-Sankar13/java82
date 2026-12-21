public class studentcon {
    private int marks = 90;

    public void displaymarks() {
        System.out.println("student mark:" + marks);
    }

    public static void main(String[] args) {
        studentcon s1 = new studentcon();
        s1.displaymarks();
    }
}