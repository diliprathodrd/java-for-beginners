class VeryAdvanceCalc extends AdvanceCalc {
    public double power(int n1, int n2) {
        return Math.pow(n1, n2);
    }
}

class AdvanceCalc extends Calc {
    public int multi(int n1, int n2) {
        return n1 * n2;
    }

    public int div(int n1, int n2) {
        return n1 / n2;
    }
}

class Calc {
    public int add(int n1, int n2) {
        return n1 + n2;
    }

    public int sub(int n1, int n2) {
        return n1 - n2;
    }
}

public class Inheritance {
    static void main(String[] args) {
        Calc calc = new Calc();
        AdvanceCalc advanceCalc = new AdvanceCalc();
        VeryAdvanceCalc veryAdvanceCalc = new VeryAdvanceCalc();

        int r1 = calc.add(4, 5);
        int r2 = calc.sub(7, 3);
        System.out.println(r1 + " " + r2);

        int r3 = advanceCalc.add(9,10);
        int r4 = advanceCalc.sub(20,3);
        int r5 = advanceCalc.multi(4,5);
        int r6 = advanceCalc.div(100,5);
        System.out.println("Results of Advance Calculator:");
        System.out.println(r3 + " " + r4 + " " + r5 + " " + r6);

        int r7 = veryAdvanceCalc.add(5,6);
        double r8 = veryAdvanceCalc.power(2,4);

        System.out.println(r7 + " " + r8);
    }
}
