//package Oops;
interface animal{
    void sound();
} 
class dog implements animal{
  public void sound(){
        System.out.println("Bark");
    }
}
class cat implements animal{
    public void sound(){
        System.out.println("Meow");
    }
}
public class Main {
    public static void main(String[] args) {
        animal a;

        a = new dog();
        a.sound();

        a = new cat();
        a.sound();
    }
}