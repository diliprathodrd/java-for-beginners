class Laptop {
    String model;
    int price;

    public String toString() {
        return model + " : " + price;
    }

    public boolean equals(Laptop that) {
        return this.model.equals(that.model) && this.price ==that.price;
    }
}

public class ObjectClass {
    static void main(String[] args) {
        Laptop laptop = new Laptop();
        laptop.model = "Lenovo Yoga";
        laptop.price = 1000;

        Laptop laptop2 = new Laptop();
        laptop2.model = "Lenovo Yoga1";
        laptop2.price = 1000;

        boolean result = laptop.equals(laptop2);

        System.out.println(result);
    }
}
