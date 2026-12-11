class MobilePhone {
    String brand;
    int price;
    static String name;

    static {
        name = "Phone";
        System.out.println("in static block");
    }

    public MobilePhone() {
        brand = "";
        price = 200;
        name = "Phone";
        System.out.println("in constructor");
    }


    public void show() {
        System.out.println(brand + " : " + price + " : " + name);
    }
}

public class StaticBlock {
    static void main(String[] args) throws ClassNotFoundException {
        // loads class without creating object
        Class.forName("MobilePhone");

//        MobilePhone mobile1 = new MobilePhone();
//        mobile1.brand = "Apple";
//        mobile1.price = 1500;
//        MobilePhone.name = "Smart Phone";
//
//        MobilePhone mobilePhone = new MobilePhone();
    }
}
