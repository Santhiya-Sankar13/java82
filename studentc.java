public class studentc {
    String name = "ABC";

    void display() {
        System.out.println(name);
    }

    void show(studentc s) {
        s.display();
    }

    void callDisplay() {
        show(this);
    }

    public static void main(String[] args) {
        studentc s1 = new studentc();
        s1.callDisplay();
    }
}
