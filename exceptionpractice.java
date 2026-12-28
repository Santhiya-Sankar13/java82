public class exceptionpractice {
    public static void main(String[] args) {
        int totalAmount = 5000;
        int quantity = 0;
        try {
            int pricePerItem = totalAmount / quantity;
            System.out.println("price per item:" + pricePerItem);
        } catch (ArithmeticException e) {
            System.out.println("error: quantity cannot be zero");
        }
        System.out.println("order details checked");
        try {
            int[] orderIds = { 101, 102, 103 };
            System.out.println("orderId:" + orderIds[5]);
        } catch (Exception e) {
            System.out.println("error: unable to process the order");
        }
        System.out.println("application completed");
    }
}
