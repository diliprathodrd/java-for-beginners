public class Operations {
    static void main() {
        int num1 = 7;
        int num2 = 5;

        // basic operations
        int sum = num1 + num2;
        int sub = num1 - num2;
        int mul = num1 * num2;
        int div = num1 / num2;
        int mod = num1 % num2;

        System.out.println(sum);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(mod);

        // increment/decrement
        int num = 5;
        num = num + 1;
        // or
        num++;  // post-increment
        ++num;  // pre-increment
        // or
        num+=1;

        System.out.println(num);
    }
}
