public class Hello {
    static void main() {
        System.out.println("Hello World!");

        // Primitive Data Types
        byte by = 127;
        System.out.println(by);

        int num1 = 3;
        int num2 = 6;
        int result = num1 + num2;
        System.out.println(result);

        short sh = 558;
        long l = 5854l;
        float f = 5.8f;
        double d = 5.8;
        char c = 'k';
        boolean b = true;

        System.out.println(sh);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(b);

        // literals
        int num3 = 0b101;
        System.out.println(num3);

        // Type conversion and casting
        byte b1 = 127;
        int a = 25;
        b1 = (byte)a;
        System.out.println(b1);

        float f1 = 5.6f;
        int x = (int)f1;
        System.out.println(x);
    }
}
