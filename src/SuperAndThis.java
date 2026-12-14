class MyFirstClass {
    MyFirstClass() {
        System.out.println("in my first class");
    }

    MyFirstClass(int n) {
        System.out.println("in my first class with int");
    }
}

class MySecondClass extends MyFirstClass {
    MySecondClass() {
        System.out.println("in my second class");
    }

    MySecondClass(int n) {
//        super(n);
        this();
        System.out.println("in my second class with int");
    }
}

public class SuperAndThis {
    static void main(String[] args) {
        /*
            by default, every constructor has a hidden method called super().
            super method calls the default constructor of super class or parent class.
            every class in Java by default extends Object class, that means if you dont have
            parent class then super method calls default constructor of Object class.
            similarly this() method calls or executes the constructor of same class.
        */
        MySecondClass mySecondClass = new MySecondClass(5);
    }
}
