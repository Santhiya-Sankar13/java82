import java.util.*;

public class shoppinglistcollection {
    public static void main(String[] args) {
        List<String> shopping = new ArrayList();
        shopping.add("dress");
        shopping.add("anarkali");
        shopping.add("zouk bag");
        shopping.add("palazzo");
        shopping.add("saree");
        shopping.add("baggy pant");
        shopping.set(2, "zouk sling bag");
        System.out.println("contains saree: " + shopping.contains("saree"));
        shopping.remove(4);
        System.out.println("final shopping list:" + shopping);

    }

}
