class A1 {
    public void show1() {
        System.out.println("in A show");
    }
}

class B1 extends A1 {
    public void show2() {
        System.out.println("in B show");
    }
}

public class UpcastingDowncasting {
    static void main(String[] args) {
        A1 a1 = (A1) new B1();  // upcasting
        a1.show1();

        B1 b1 = (B1) a1;  // downcasting
        b1.show2();
    }
}
