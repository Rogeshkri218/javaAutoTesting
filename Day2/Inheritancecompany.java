class employees {
    void salary() {
     System.out.println("Employees salary not defined");
    }
}
 class contract extends employees{
    void salary() {
        System.out.println(" permanent salary = 50000 ");
    }
 }
  
 class permanent extends employees{
    void salary() {
        System.out.println("contract salary = 45000");
    }
 }
 public class Inheritancecompany {
    public static void main(String[] args) {
        employees e1 = new permanent();
        employees e2 = new contract();
        e1.salary();
        e2.salary();


    }
 }