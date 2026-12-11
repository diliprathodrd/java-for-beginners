class  Calculator {
    public int add(int x, int y) {
        return x + y;
    }
}
public class Demo {
    static void main() {
        int num1 = 4;
        int num2 = 5;

        Calculator calculator = new Calculator();
        int result = calculator.add(num1, num2);
        System.out.println("Sum: " + result);
//        int result = num1 + num2;
//        System.out.println(result);
    }
}
