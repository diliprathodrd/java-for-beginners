class Computer {
    public void playMusic() {
        System.out.println("Computer play music");
    }

    public String getMeAPen(int cost) {
        if (cost >= 10) {
            return "Pen";
        }
        return "Nothing";
    }
}

public class Methods {
    static void main(String[] args) {
        Computer computer = new Computer();
        computer.playMusic();
        String str = computer.getMeAPen(10);
        System.out.println(str);
    }
}
