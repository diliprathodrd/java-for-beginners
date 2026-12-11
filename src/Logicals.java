public class Logicals {
    static void main() {
        // Logical operators

        /*
         * AND
         * T    T    T
         * T    F    F
         * F    T    F
         * F    F    F
         * */

        /*
         * OR
         * T    T    T
         * T    F    T
         * F    T    T
         * F    F    F
         * */

        /*
         * NOT
         * T    F
         * F    T
         * */

        int x = 7;
        int y = 5;
        int a = 5;
        int b = 9;

        boolean result = x < y || a < b;
        System.out.println(result);
        System.out.println(!result);
    }
}
