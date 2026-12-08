public class logical {
    public static void main(String[] args) {
        int attendance = 80;
        boolean feepaid = true;
        System.out.println(attendance >= 75 && feepaid);
        boolean hasId = false;
        boolean hasPass = true;
        System.out.println(hasId || hasPass);
        boolean isAbsent = false;
        System.out.println(!isAbsent);

    }
}
