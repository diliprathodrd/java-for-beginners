public class Loops {
    static void main() {
        // repeat this statement 4 times
        // loop - while, do while, for
        System.out.println("hi");

        // while loop
        int i = 1;

        while (i <= 4) {
            System.out.println("hi " + i);
            int j = 1;
            while (j <= 3) {
                System.out.println("Hello");
                j++;
            }
            i++;
        }
        System.out.println("Bye " + i);

        // do while loop
        int a = 1;
        do {
            System.out.println("do while " + a);
            a++;
        } while (a <= 4);

        // for loop
        for (int x = 0; x <= 3; x++) {
            System.out.println("for loop " + x);
        }

        for (int day = 1; day <= 5; day++) {
            System.out.println("Day " + day);
            for (int hours = 1; hours <= 9; hours++) {
                System.out.println(" " + (hours + 8) + " - " + (hours + 9));
            }
        }
    }
}
