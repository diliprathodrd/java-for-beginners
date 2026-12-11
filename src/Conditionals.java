public class Conditionals {
    static void main() {

        // if-else
        int x = 18;

        if (x > 10) {
            System.out.println("Hello");
        } else {
            System.out.println("Bye");
        }

        if (x > 10 && x <= 20) {
            System.out.println("in range");
        }

        // if else-if
        int a, b, c;
        a = 8;
        b = 9;
        c = 10;

        if (a > b && a > c) {
            System.out.println(a);
        } else if (b > c) {
            System.out.println(b);
        } else {
            System.out.println(c);
        }

        int num = 10;
        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        // ternary operators
        String result = num % 2 == 0 ? "Even" : "Odd";
        System.out.println(result);

        // switch
        int day = 8;
        if (day == 1) {
            System.out.println("Monday");
        } else if (day == 2) {
            System.out.println("Tuesday");
        } else if (day == 3) {
            System.out.println("Wednesday");
        } else if (day == 4) {
            System.out.println("Thursday");
        } else if (day == 5) {
            System.out.println("Friday");
        } else if (day == 6) {
            System.out.println("Saturday");
        } else if (day == 7) {
            System.out.println("Sunday");
        } else {
            System.out.println("Enter valid day");
        }

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Enter valid day");


        }
    }
}
