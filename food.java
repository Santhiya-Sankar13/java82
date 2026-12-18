public class food {
    String foodname1;
    String foodname2;

    static void display() {
        System.out.println("CLICK THE MENU CARD");
    }

    // instance
    void displayfood() {
        System.out.println("below the food name " + foodname1);
        System.out.println("below the food name " + foodname2);

    }

    public static void main(String[] args) {
        food.display();
        // create a object
        food s1 = new food();
        s1.foodname1 = "chicken rice";
        s1.foodname2 = " noodels";
        s1.displayfood();

    }
}
