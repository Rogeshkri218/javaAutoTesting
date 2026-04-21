abstract class Product {
    abstract double calculatePrice();
}

class Electronics extends Product {
    double price = 50000;

    double calculatePrice() {
        return price + (price * 0.18);
    }
}

class Clothing extends Product {
    double price = 1000;

    double calculatePrice() {
        return price - (price * 0.2);
    }
}

public class abstarctiononline {
    public static void main(String[] args) {
        Product p1 = new Electronics();
        Product p2 = new Clothing();

        System.out.println("Electronics Price: " + p1.calculatePrice());
        System.out.println("Clothing Price: " + p2.calculatePrice());
    }
} 
  

