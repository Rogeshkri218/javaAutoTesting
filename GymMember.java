class GymMember {
    String name;
    int age;
    String plan;
    double fee;

    GymMember(String name, int age, String plan) {
        this.name = name;
        this.age = age;
        this.plan = plan;

       
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Plan: " + plan);
        System.out.println("Fee: " + fee);
    }

    public static void main(String[] args) {
        GymMember m1 = new GymMember("Rogesh", 21, "Monthly");
        GymMember m2 = new GymMember("Arun", 23, "Yearly");

        m1.display();
        m2.display();
    }
}