public class passobjec {
    String name;

    static void changemain(passobjec s) {
        s.name = "sowmi";

    }

    public static void main(String[] args) {

        passobjec s1 = new passobjec();
        s1.name = "kavitha";
        System.out.println("before: " + s1.name);
        changemain(s1);
        System.out.println("after:" + s1.name);

    }
}
