class Mobile {
    String brand;
    int price;
    String network;
    static String name;

    public void show() {
        System.out.println(brand + " : " + price + " : " + name);
    }

    public static void show1(Mobile mobile) {
        // we can not use non-static variables in static method but we can use them with object reference
        System.out.println(mobile.brand + " : " + mobile.price + " : " + name);
    }
}

public class Static {
    static void main(String[] args) {
        Mobile mobile1 = new Mobile();
        mobile1.brand = "Apple";
        mobile1.price = 1500;
        Mobile.name = "Smart Phone";

        Mobile mobile2 = new Mobile();
        mobile2.brand = "Samsung";
        mobile2.price = 1700;
        Mobile.name = "Smart Phone";

        mobile1.show();
        mobile2.show();
        Mobile.show1(mobile1);
    }
}
