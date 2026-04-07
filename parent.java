class parent{
    parent(){
        System.out.println("parent constructor");
    }
}
class child extends parent{
    child() {
        super();
        System.out.println("child constructor");
    }
    public static void main(String[] args) {
        new child();
    }
}