
class Payment {


    void pay(int amount) {
        System.out.println("Paid ₹" + amount);
    }

    void pay(double amount) {
        System.out.println("Paid ₹" + amount + " (double)");
    }
}

class UPI extends Payment {

    
    void pay(int amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}


class CreditCard extends Payment {

    
    void pay(int amount) {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
}


class Cash extends Payment {

    // Overriding
    void pay(int amount) {
        System.out.println("Paid ₹" + amount + " using Cash");
    }
}


class Main {
    public static void main(String[] args) {

        System.out.println(" ");
        Payment p = new Payment();
        p.pay(500);
        p.pay(500.75);

        System.out.println("");
        Payment pay;

        pay = new UPI();
        pay.pay(1000);

        pay = new CreditCard();
        pay.pay(2000);

        pay = new Cash();
        pay.pay(300);
    }
}