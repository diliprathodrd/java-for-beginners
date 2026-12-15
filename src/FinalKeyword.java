// final can be used with - variables, methods, classes

final class AAA {  // making class final means stopping inheritance for that class
    public final void show() { // making method final means stopping method overriding for that class
        System.out.println("in AAA show");
    }

    public void add(int a, int b) {
        System.out.println(a+b);
    }
}

public class FinalKeyword {
    static void main(String[] args) {
        final int num = 8;
//        num = 9;
        // cant update final variables as they become constants
        System.out.println(num);

        AAA aaa = new AAA();
        aaa.show();
        aaa.add(4,5);
    }
}
