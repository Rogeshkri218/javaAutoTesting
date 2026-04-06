import java.util.*;
  public class onlineshopdis{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double disproft = 0;
        double totalamount = 0;
        if(a > 5000){
            disproft = a * 0.5;
            totalamount = a - disproft;
            System.out.println(totalamount);
        }else if( a < 2000 || a < 4999){
            disproft = a * 0.2;
            totalamount = a - disproft;
            System.out.println(totalamount);
        }else{
            System.out.println(a);
        }

    }
  }