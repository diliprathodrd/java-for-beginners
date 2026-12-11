class Human {
    private int age;
    private String name;

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        // this acts as current object, from where method is calling
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class EncapsulationDemo {
    static void main(String[] args) {
        Human human = new Human();
//        human.age = 11;
//        human.name = "Navin";

        human.setAge(32);
        human.setName("Dilip");

        System.out.println(human.getName() + " - " + human.getAge());
    }
}
