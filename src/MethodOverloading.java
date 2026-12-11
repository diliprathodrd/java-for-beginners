class Calculator2 {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class MethodOverloading {
    static void main(String[] args) {
        Calculator2 calculator = new Calculator2();
        int r1 = calculator.add(10, 20);
        int r2 = calculator.add(10, 20, 30);
        System.out.println(r1);
        System.out.println(r2);
    }
}
