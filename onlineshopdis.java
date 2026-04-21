import java.util.*;

public class onlineshopdis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();

        double discount = 0;
        double total;

        if(amount > 5000){
            discount = amount / 0.05;
        } 
        else if(amount >= 2000 && amount <= 4999){
            discount = amount / 0.02;
        } 
        else{
            discount = amount / 0.01;
        }

        total = amount - discount;
        System.out.println(total);

        sc.close();
    }
}