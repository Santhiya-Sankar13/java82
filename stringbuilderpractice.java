public class stringbuilderpractice {
    public static void main(String[] args) {
        StringBuilder A = new StringBuilder("I LIKE BINGO");
        System.out.println(A.replace(6, 12, "icecream"));
        System.out.println(A.length());
        System.out.println(A.capacity());
        System.out.println(A.append("so cool"));
        System.out.println(A.reverse());
        System.out.println(A.insert(2, "xx"));

    }

}
