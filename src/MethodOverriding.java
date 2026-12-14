class OneClass {
    public void show() {
        System.out.println("in A show");
    }

    public void config() {
        System.out.println("in A config");
    }
}

class TwoClass extends OneClass {
    public void show() {
        System.out.println("in B show");
    }
}

public class MethodOverriding {
    static void main(String[] args) {
        TwoClass twoClass = new TwoClass();
        twoClass.show();
        twoClass.config();
    }
}
