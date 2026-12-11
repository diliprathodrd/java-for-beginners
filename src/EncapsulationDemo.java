class Human {
    private int age;
    private String name;

    public Human() {
        age = 12;
        name = "John";
    }

    public Human(int age, String name) {
        this.age = age;
        this.name = name;
    }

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
        Human human2 = new Human(18, "Virat");
        System.out.println(human.getName() + " - " + human.getAge());
//        human.age = 11;
//        human.name = "Navin";

//        human.setAge(32);
//        human.setName("Dilip");

//        System.out.println(human.getName() + " - " + human.getAge());
        System.out.println(human2.getName() + " - " + human2.getAge());
    }
}
