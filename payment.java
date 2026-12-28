abstract class Paymentsystem {
    abstract void pay();
}

class UPIPayment extends Paymentsystem {
    @Override
    void pay() {
        System.out.println("Payment through UPI");
    }
}

class CreditCard extends Paymentsystem {
    @Override
    void pay() {
        System.out.println("Payment through Credit Card");
    }
}

class NetBanking extends Paymentsystem {
    @Override
    void pay() {
        System.out.println("Payment through Net Banking");
    }
}

public class payment {
    public static void main(String[] args) {

        UPIPayment upi = new UPIPayment();
        CreditCard card = new CreditCard();
        NetBanking net = new NetBanking();

        upi.pay();
        card.pay();
        net.pay();
    }
}
